# Snyk Jenkins sample

Tests supported dependency manifests in the checked-out repository and fails
the build for HIGH or CRITICAL vulnerabilities. The JSON result is archived as
`snyk-report.json`.

## Run it

1. Install Node.js/npm on the Jenkins agent and enable the **Credentials
   Binding** plugin.
2. Add a Jenkins **Secret text** credential with ID `snyk-token`. Store the
   Snyk API token there; do not put it in the Jenkinsfile or repository.
3. Create a Pipeline job using **Pipeline script from SCM** and set **Script
   Path** to `security-tool-integrations/snyk/Jenkinsfile`.
4. Build the job and inspect its console log and archived report.

The CLI is pinned to `snyk@1.1309.1` and fetched with `npx`. The scan needs
outbound access. Snyk receives dependency metadata, so check your organization's
data-handling requirements before scanning private repositories.

Local run from the repository root with `SNYK_TOKEN` already set in the shell:

```bash
npx --yes snyk@1.1309.1 test --all-projects --severity-threshold=high
```

The sample scans dependencies, not source code. Add Snyk Code scanning only if
your organization has the required Snyk entitlement and has approved sending
source for analysis.
