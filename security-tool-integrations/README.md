# Jenkins Security Tool Integrations

Four small, independent Jenkins pipelines show how to add common security checks
to CI. Each tool has its own directory, Jenkinsfile, and run guide:

| Tool | Purpose | Jenkinsfile | Report |
|---|---|---|---|
| Trivy | Filesystem dependency and IaC vulnerability scanning | [trivy/Jenkinsfile](./trivy/Jenkinsfile) | `trivy-report.json` |
| Snyk | Open-source dependency vulnerability scanning | [snyk/Jenkinsfile](./snyk/Jenkinsfile) | `snyk-report.json` |
| Checkov | Terraform infrastructure-as-code checks | [checkov/Jenkinsfile](./checkov/Jenkinsfile) | `checkov-report.json` |
| Gitleaks | Secret scanning across Git history | [gitleaks/Jenkinsfile](./gitleaks/Jenkinsfile) | `gitleaks-report.json` |

Tool versions are pinned in the Jenkinsfiles for repeatable learning examples.
Review and update these pins regularly; in a hardened environment, pin scanner
container images by digest and restrict who can update them.

## Before you start

- Use a Linux Jenkins agent with Git and Docker installed and working. Trivy,
  Checkov, and Gitleaks run as pinned Docker containers. Docker access grants
  broad control of the agent, so use a dedicated, disposable agent rather than
  the Jenkins controller.
- The Snyk example needs Node.js/npm and outbound network access. Create a
  Jenkins **Secret text** credential with ID `snyk-token` containing a Snyk API
  token. The Credentials Binding plugin is required.
- Enable Jenkins **Pipeline** and **Git** plugins. No scanner needs to be
  installed globally on the agent.
- Configure SCM checkout to use the branch containing these samples. For
  Gitleaks, disable shallow cloning if you want to scan the complete Git
  history.
- These examples fail the build when the configured scan detects findings or
  cannot complete. Review findings; do not suppress a result just to make the
  sample green.

## Create and run the jobs

Create one Jenkins **Pipeline** job per tool:

1. Choose **New Item**, enter a job name (for example, `security-trivy`), select
   **Pipeline**, and choose **OK**.
2. Under **Pipeline**, choose **Pipeline script from SCM**, select **Git**, and
   enter the repository URL and branch.
3. Set **Script Path** to the path in the table below and save.
4. Choose **Build Now**. Open **Console Output** and **Artifacts** to see the
   scan and its report.

| Job | Script Path |
|---|---|
| Trivy | `security-tool-integrations/trivy/Jenkinsfile` |
| Snyk | `security-tool-integrations/snyk/Jenkinsfile` |
| Checkov | `security-tool-integrations/checkov/Jenkinsfile` |
| Gitleaks | `security-tool-integrations/gitleaks/Jenkinsfile` |

`security-tool-integrations/checkov/examples/main.tf` intentionally contains a
public SSH ingress rule to demonstrate a failing security gate. It defines no
provider or credentials and must not be applied. Fix or remove that example
before expecting the Checkov job to pass.

## Local quick starts

Run these from the repository root on a machine with Docker. They use the same
scanner versions as the Jenkinsfiles:

```bash
docker run --rm -v "$PWD:/workspace" -w /workspace aquasec/trivy:0.77.0 \
  fs --scanners vuln,misconfig --severity HIGH,CRITICAL --ignore-unfixed \
  --exit-code 1 --format table .

docker run --rm -e SNYK_TOKEN -v "$PWD:/workspace" -w /workspace node:22-bookworm \
  sh -lc 'npx --yes snyk@1.1309.1 test --all-projects --severity-threshold=high'

docker run --rm -v "$PWD:/workspace" bridgecrew/checkov:3.4.15 \
  --directory /workspace/security-tool-integrations/checkov/examples \
  --framework terraform

docker run --rm -v "$PWD:/workspace" -w /workspace \
  ghcr.io/gitleaks/gitleaks:v8.30.1 git --redact .
```

For Snyk, first export `SNYK_TOKEN` in the local shell; never put the token in
the command text, a Jenkinsfile, or source control. Snyk sends dependency
metadata to its service. Confirm your organization's data-handling policy
before using it on private projects.

## Operational notes

- Trivy uses filesystem scanning for vulnerabilities and IaC; it does not build
  or scan a container image. For an image gate, build the image in CI and change
  the command to `trivy image <image-name>`.
- Snyk's gate threshold is HIGH. The token is injected only for the scan step.
- Checkov scans Terraform. Update its directory/framework for CloudFormation,
  Kubernetes, Helm, or another supported IaC format.
- Gitleaks scans Git history and redacts detected secrets in output. Revoke and
  rotate any exposed credential; removing it from the latest file alone does
  not remove it from commit history.
- Scanner results are archived even when a scan fails. Reports may contain
  project or dependency metadata; restrict access to Jenkins artifacts.
