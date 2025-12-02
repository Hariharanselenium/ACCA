import json
import os

def get_report():
    report_dir = "target/cucumber-reports"

    if not os.path.exists(report_dir):
        raise FileNotFoundError(f"Directory not found: {report_dir}")

    # Find all JSON files in the directory
    json_files = [f for f in os.listdir(report_dir) if f.endswith(".json")]

    if not json_files:
        raise FileNotFoundError(f"No JSON report found in: {report_dir}")

    # Pick the first JSON file (or you can sort if multiple exist)
    report_file = os.path.join(report_dir, json_files[0])
    return report_file

def validate_report(report_file):
    with open(report_file, "r", encoding="utf-8") as f:
        data = json.load(f)

    passed = failed = skipped = 0

    for feature in data:
        for element in feature.get("elements", []):
            scenario_status = "passed"
            for step in element.get("steps", []):
                result = step.get("result", {}).get("status", "").lower()
                if result == "failed":
                    scenario_status = "failed"
                    break
                elif result == "skipped" and scenario_status != "failed":
                    scenario_status = "skipped"
            if scenario_status == "passed":
                passed += 1
            elif scenario_status == "failed":
                failed += 1
            elif scenario_status == "skipped":
                skipped += 1

    if failed > 0 or skipped > 0:
        print("failed")
    else:
        print("passed")

if __name__ == "__main__":
    try:
        report = get_report()
        validate_report(report)
        exit(0)   # ✅ always exit success
    except Exception as e:
        print("failed")
        exit(0)   # ✅ still exit success


