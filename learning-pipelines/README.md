# Jenkins Pipeline Tutorials

This folder contains small, independent Jenkins pipeline tutorials. Each tutorial has its own directory and a single `Jenkinsfile`, so you can learn one concept at a time and test it in a Killercoda Jenkins playground.

## Learning sequence

| Tutorial | Topic | Real-time example |
|---|---|---|
| [01-basic-stages](./01-basic-stages/) | Sequential stages and shell steps | Compile, test, and package a service |
| [02-parameters-environment](./02-parameters-environment/) | Parameters and environment variables | Select a release environment |
| [03-script-and-conditions](./03-script-and-conditions/) | Groovy script blocks and conditions | Decide whether a release is production |
| [04-artifacts](./04-artifacts/) | Files, fingerprints, and artifacts | Create and archive a release manifest |
| [05-parallel](./05-parallel/) | Parallel branches and fail-fast | Run unit, security, and style checks together |
| [06-retry](./06-retry/) | Retry and transient failures | Retry a flaky service-health check |
| [07-timeout](./07-timeout/) | Pipeline and step timeout | Stop a hanging deployment check |
| [08-input-and-post](./08-input-and-post/) | Manual approval and post actions | Approve a production deployment |

## Run on Killercoda

1. Start the Jenkins playground and open the Jenkins dashboard.
2. Create a new **Pipeline** item.
3. Open a tutorial directory and copy its `Jenkinsfile`.
4. In Jenkins, select **Pipeline script**, paste the file, and choose **Save**.
5. Choose **Build Now**.
6. Use **Build with Parameters** when the tutorial contains parameters.

The tutorials use only `agent any`, built-in Declarative Pipeline steps, and POSIX shell commands. They do not require Maven, Docker, or a Git repository.

## Recommended order

Start with `01-basic-stages`, then continue in numeric order. Later tutorials reuse concepts from earlier examples, but each tutorial can also be run independently.
