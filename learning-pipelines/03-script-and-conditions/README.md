# 03 - Groovy Script Blocks and Conditions

## What you learn

- `script` blocks allow Groovy variables, loops, and conditions.
- `if` statements can select different runtime behavior.
- `when` controls whether a declarative stage executes.
- An environment variable can pass a decision to later stages.

## Real-time example

A release pipeline evaluates the selected environment:

- `DEV` and `QA` use the standard release path.
- `PRODUCTION` runs an additional production-only check.

## Run on Killercoda

1. Create a Jenkins **Pipeline** item.
2. Paste this directory's `Jenkinsfile`.
3. Choose **Build with Parameters**.
4. Run once with `QA`, then run again with `PRODUCTION`.

## Expected result

For `QA`, the production-only stage is skipped. For `PRODUCTION`, the stage executes and the console shows the stricter release path.

## Try it

- Add a `QA`-only stage with `when`.
- Change the condition to check `params.ENVIRONMENT != 'DEV'`.
- Set `currentBuild.description` to include the selected release path.
