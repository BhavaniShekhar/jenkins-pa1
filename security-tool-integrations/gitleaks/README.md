# Gitleaks Jenkins sample

Scans Git commit history for secrets, redacts secret values in scanner output,
and archives `gitleaks-report.json`. A finding fails the build. Revoke and rotate
any exposed credential; removing it from the current file does not erase it
from Git history.

## Run it

1. Use a Linux Jenkins agent with Docker installed and permission to run
   containers. Keep Docker-enabled agents isolated from the Jenkins controller.
2. In the Jenkins Git SCM configuration, disable shallow cloning to include the
   full repository history.
3. Create a Pipeline job using **Pipeline script from SCM** and set **Script
   Path** to `security-tool-integrations/gitleaks/Jenkinsfile`.
4. Build the job and inspect the console log and archived report. Reports redact
   matched secret values, but limit artifact access as usual.

The image is pinned to `ghcr.io/gitleaks/gitleaks:v8.30.1`.

Local run from a clone of the repository:

```bash
docker run --rm -v "$PWD:/workspace" -w /workspace \
  ghcr.io/gitleaks/gitleaks:v8.30.1 git --redact .
```

Gitleaks scans the available Git history. A shallow clone or a non-Git
directory cannot provide complete history coverage.
