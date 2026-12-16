# Checkov Jenkins sample

Scans Terraform in the checked-out workspace and archives
`checkov-report.json`. The included
[`examples/main.tf`](./examples/main.tf) intentionally allows SSH from anywhere,
so the example job is expected to fail until that rule is fixed or the training
fixture is removed. It has no provider configuration and must not be applied.

## Run it

1. Use a Linux Jenkins agent with Docker installed and permission to run
   containers. Keep Docker-enabled agents isolated from the Jenkins controller.
2. Create a Pipeline job using **Pipeline script from SCM** and set **Script
   Path** to `security-tool-integrations/checkov/Jenkinsfile`.
3. Build the job, inspect **Console Output**, and review the archived
   `checkov-report.json`.
4. For a real project, remove the training fixture or update the Jenkinsfile's
   `--directory /workspace` to the IaC directory you want checked.

The scanner image is pinned to `bridgecrew/checkov:3.4.15`. The sample selects
Terraform; Checkov also supports other IaC formats.

Local run from the repository root:

```bash
docker run --rm -v "$PWD:/workspace" bridgecrew/checkov:3.4.15 \
  --directory /workspace/security-tool-integrations/checkov/examples \
  --framework terraform
```
