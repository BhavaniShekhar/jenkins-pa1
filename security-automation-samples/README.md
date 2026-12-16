# Jenkins Security Automation Samples for Java

This folder contains a small Java HTTP application and three independent Jenkins
pipelines. Each pipeline runs the application's automated unit tests before its
security check:

| Jenkinsfile | Security check | Tool |
|---|---|---|
| `Jenkinsfile.sast` | Static application security testing | Semgrep |
| `Jenkinsfile.dast` | Dynamic application security testing | OWASP ZAP baseline scan |
| `Jenkinsfile.sca` | Software composition analysis | OWASP Dependency-Check |

These are educational examples, not production security gates. Review and tune
the rules, thresholds, tool versions, and credentials for your environment.

## Prerequisites

### Killercoda playground

Start an Ubuntu playground with enough time and memory to run Jenkins, Maven, and
Docker. Jenkins should run on the playground VM or on an agent with access to
the same workspace and Docker daemon.

Install the Java build/runtime and supporting tools on the Jenkins agent:

```bash
sudo apt update
sudo apt install -y openjdk-21-jdk maven docker.io curl
sudo systemctl enable --now docker
```

Ensure the Jenkins agent user can access Docker. For a Jenkins service running
as `jenkins`:

```bash
sudo usermod -aG docker jenkins
sudo systemctl restart jenkins
```

Group membership grants broad host-level privileges. Use this only in the
disposable playground; use isolated, least-privilege agents for real CI.

Verify the tools as the Jenkins agent user:

```bash
java -version
mvn -version
docker version
curl --version
```

The agent needs outbound internet access to Maven Central and the container
registry. OWASP Dependency-Check also downloads vulnerability data from NVD;
the first run can take several minutes. An NVD API key is recommended to reduce
rate limiting. Do not put keys in a Jenkinsfile or commit them to source control.

### Jenkins setup

If Jenkins is not installed yet, follow the repository's
[Ubuntu/Killercoda installation guide](../install-on-ubuntu.md). Install/enable
the **Pipeline**, **Git**, and **JUnit** plugins. Add a Jenkins agent that has
the prerequisites above. The DAST and SAST jobs use the Docker CLI to run their
scanner containers, so Docker access is required for those two jobs. The SCA
job uses Maven and does not require Docker. The optional NVD-key setup also
requires the **Credentials Binding** plugin.

## How-to

### 1. Get the code

From the Killercoda terminal, clone the repository and change into it:

```bash
git clone https://github.com/BhavaniShekhar/jenkins-pa1.git
cd jenkins-pa1
```

If you are working from a fork, use your fork's clone URL instead.

### 2. Run the Java sample locally (optional)

```bash
cd security-automation-samples
mvn -B clean test
mvn -B package
java -jar target/security-automation-sample.jar
```

In another terminal, confirm the local endpoints respond:

```bash
curl http://127.0.0.1:8080/
curl http://127.0.0.1:8080/health
```

Stop the app with `Ctrl+C`.

### 3. Create a Jenkins pipeline job

Repeat these steps to create three separate jobs:

1. In Jenkins, choose **New Item**, enter a job name (for example,
   `java-security-sast`), select **Pipeline**, then choose **OK**.
2. Under **Pipeline**, set **Definition** to **Pipeline script from SCM**.
3. Set **SCM** to **Git** and enter the repository clone URL. Add repository
   credentials only if the repository is private.
4. Set the branch to the branch containing these files.
5. Set **Script Path** to the matching path below, then choose **Save**:

   | Job | Script Path |
   |---|---|
   | SAST | `security-automation-samples/Jenkinsfile.sast` |
   | DAST | `security-automation-samples/Jenkinsfile.dast` |
   | SCA | `security-automation-samples/Jenkinsfile.sca` |

6. Choose **Build Now**, then open **Console Output** and **Test Result** to
   follow the stages and unit-test results.

The pipelines check out the configured branch, build and test the Java sample,
run their security scan, and archive reports when available. SAST and DAST fail
the build on scanner errors/findings according to the scanner's configured
behavior. SCA is configured to fail when a dependency vulnerability has a CVSS
score of 7.0 or higher.

### 4. Optional NVD API key for SCA

Create a Jenkins **Secret text** credential with ID `nvd-api-key`. To use it,
wrap the Dependency-Check Maven command in the SCA Jenkinsfile with Jenkins
Credentials Binding, passing the secret as a Maven property:

```groovy
withCredentials([string(credentialsId: 'nvd-api-key', variable: 'NVD_API_KEY')]) {
    sh 'mvn -B org.owasp:dependency-check-maven:12.1.0:check -DfailBuildOnCVSS=7 -DnvdApiKey="$NVD_API_KEY" -Dformats=HTML,JSON'
}
```

Do not enable shell tracing (`set -x`) around secret use. The example runs
without this optional credential, but NVD rate limits may delay or block updates.

## Reports and troubleshooting

- **JUnit:** `security-automation-samples/target/surefire-reports/*.xml`
- **Semgrep:** `security-automation-samples/semgrep-report.json`
- **ZAP:** `security-automation-samples/zap-report.html` and
  `security-automation-samples/zap-report.json`
- **Dependency-Check:** `security-automation-samples/target/dependency-check-report.html`
  and `security-automation-samples/target/dependency-check-report.json`

If a job cannot start its scanner, check that Docker is running and accessible
to the Jenkins agent. For SCA download failures, check outbound network access
and NVD rate limits. Scanner findings should be investigated and handled through
the project's normal security review process; do not suppress findings solely
to make a sample build pass.

## Conclusion

These three small pipelines demonstrate how automated tests can be combined
with code analysis (SAST), a baseline scan of a locally running application
(DAST), and dependency vulnerability analysis (SCA) in Jenkins. They are
intended for learning in a disposable Killercoda environment. Before adapting
them for production, use isolated agents, controlled tool versions, managed
credentials, reviewed scan policies, and a documented process for triaging
findings.
