import os
import sys
import zipfile
import argparse
import requests
import base64
import io

# Force stdout to UTF-8 to support emojis on Windows
sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding='utf-8')


def get_latest_spark_folder(base="ExtentReports"):
    """Find the latest SparkReport folder inside ExtentReports"""
    if not os.path.exists(base):
        print(f"⚠️ Base folder '{base}' not found.")
        return None
    folders = [f for f in os.listdir(base)
               if f.startswith("AutomationReport_") and os.path.isdir(os.path.join(base, f))]
    if not folders:
        return None
    folders.sort(reverse=True)  # Latest first
    return os.path.join(base, folders[0])


def zip_folder(folder_path, output_path):
    """Create a zip archive of a folder"""
    with zipfile.ZipFile(output_path, "w", zipfile.ZIP_DEFLATED) as zipf:
        for root, _, files in os.walk(folder_path):
            for file in files:
                path = os.path.join(root, file)
                arcname = os.path.relpath(path, start=folder_path)
                zipf.write(path, arcname)


def get_mime_type(file_path):
    """Simple MIME type resolver"""
    mime_types = {
        '.zip': 'application/zip',
        '.pdf': 'application/pdf',
        '.txt': 'text/plain',
        '.doc': 'application/msword',
        '.docx': 'application/vnd.openxmlformats-officedocument.wordprocessingml.document',
        '.xls': 'application/vnd.ms-excel',
        '.xlsx': 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
        '.ppt': 'application/vnd.ms-powerpoint',
        '.pptx': 'application/vnd.openxmlformats-officedocument.presentationml.presentation',
        '.jpg': 'image/jpeg',
        '.jpeg': 'image/jpeg',
        '.png': 'image/png',
        '.gif': 'image/gif',
    }
    ext = os.path.splitext(file_path)[1].lower()
    return mime_types.get(ext, 'application/octet-stream')


def build_auth_header(email, api_token):
    """Create Basic Auth header from email and API token"""
    user_pass = f"{email}:{api_token}"
    b64 = base64.b64encode(user_pass.encode("utf-8")).decode("utf-8")
    return {"Authorization": f"Basic {b64}"}


def upload_file_to_confluence(page_id, email, api_token, file_path):
    """Upload a file to Confluence"""
    url = f"https://cpraedcourse.atlassian.net/wiki/rest/api/content/{page_id}/child/attachment"
    headers = {
        "X-Atlassian-Token": "no-check",
        **build_auth_header(email, api_token)
    }
    filename = os.path.basename(file_path)
    mime_type = get_mime_type(file_path)

    try:
        with open(file_path, 'rb') as f:
            files = {'file': (filename, f, mime_type)}
            data = {'comment': 'Uploaded via automation pipeline'}
            response = requests.post(url, headers=headers, files=files, data=data)

        print(f"🌐 Status Code: {response.status_code}")
        if response.status_code in (200, 201):
            print("✅ File uploaded successfully!")
            return True
        else:
            print(f"❌ Upload failed: {response.text}")
            return False
    except FileNotFoundError:
        print(f"❌ File not found: {file_path}")
        return False
    except Exception as e:
        print(f"❌ Unexpected error: {str(e)}")
        return False


def main():
    parser = argparse.ArgumentParser(description="Zip latest SparkReport and upload to Confluence")
    parser.add_argument("page_id", help="Confluence page ID")
    parser.add_argument("email", help="Atlassian account email")
    parser.add_argument("api_token", help="Atlassian API token")
    args = parser.parse_args()

    latest_folder = get_latest_spark_folder()
    if not latest_folder:
        print("⚠️ No SparkReport folders found.")
        sys.exit(1)

    zip_name = latest_folder + ".zip"
    zip_folder(latest_folder, zip_name)
    print(f"✅ Zipped latest report: {zip_name}")

    success = upload_file_to_confluence(args.page_id, args.email, args.api_token, zip_name)
    sys.exit(0 if success else 1)


if __name__ == "__main__":
    main()
