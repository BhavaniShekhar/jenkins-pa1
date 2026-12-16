# Trivy Jenkins sample

Scans the checked-out workspace for dependency vulnerabilities and IaC
misconfigurations. It fails on HIGH or CRITICAL findings that have a fix and
archives `trivy-report.json`.

## Run it

1. Use a Linux Jenkins agent with Docker installed and permission to run
   containers. Keep Docker-enabled agents isolated from the Jenkins controller.
2. Create a Pipeline job using **Pipeline script from SCM** and set **Script
   Path** to `security-tool-integrations/trivy/Jenkinsfile`.
3. Build the job and review the console log and archived `trivy-report.json`.

The scanner image is pinned to `aquasec/trivy:0.77.0`. The pipeline checks out
the configured repository revision and scans `.`. It intentionally does not
scan secrets (Gitleaks is the separate secret-scanning sample) or container
images. For an image gate, build the image first and use `trivy image` on that
image instead.

Local run from the repository root:

```bash
docker run --rm -v "$PWD:/workspace" -w /workspace aquasec/trivy:0.77.0 \
  fs --scanners vuln,misconfig --severity HIGH,CRITICAL --ignore-unfixed \
  --exit-code 1 --format table .
```

The scanner needs outbound access to download its vulnerability database.
Review results rather than weakening the threshold to get a green build.
