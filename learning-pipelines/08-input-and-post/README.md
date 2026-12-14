# 08 - Manual Input and Post Actions

## What you learn

- `input` pauses a pipeline and waits for human approval.
- `when` can skip approval and deployment stages.
- `post.always` runs after every result.
- `post.success` and `post.failure` run for specific results.
- `post.aborted` runs when the build is cancelled.
- `post.cleanup` runs after the other post conditions.

## Real-time example

A release pipeline:

1. Creates a release package.
2. Waits for deployment approval.
3. Deploys to the selected environment.
4. Cleans temporary files.

Deployment is disabled by default, so the first run is safe.

## Run on Killercoda

1. Create a Jenkins **Pipeline** item.
2. Paste this directory's `Jenkinsfile`.
3. Choose **Build with Parameters**.
4. First run with `DEPLOY` disabled.
5. Run again with `DEPLOY` enabled and approve the input prompt.

## Expected result

When deployment is disabled, the approval and deployment stages are skipped. When enabled, Jenkins pauses at the approval stage and waits for a user to choose **Approve Deployment**.

## Try it

- Change `ENVIRONMENT` to `PRODUCTION` and approve it.
- Add `submitterParameter: 'APPROVER'` to the input step.
- Add a `post.unstable` condition.
