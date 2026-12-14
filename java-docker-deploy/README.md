Login your GitHub account (If you do not have one, please create it before you continue the following steps).

Looking at your current directory (`~/jenkins-pa1/java-docker-deploy`), you already have `pom.xml` and `Dockerfile` in place. Tested this on kIllercoda Ubuntu playground so :

* Ensure Maven and Docker are installed in this Ubuntu playground.

1. Install Maven and Docker (if not already present)
   Killercoda's plain Ubuntu 24.04 environment typically needs Maven and Docker installed before building:

```Shell
apt update && apt install -y maven 

#Verification: Run 
mvn -v && docker -v #to confirm both versions print without errors.
```



2. Build the Java WAR Artifact with Maven
   Compile the project and package the .war file into the target/ directory:

```Shell
mvn clean package
```

Verification: Run 	ls -lh target/*.war	 to verify the .war file was generated and note its exact filename (e.g., target/*war).

3. Dockerfile which already we got it from git repo

*Verification:* Run `cat Dockerfile` to confirm the file is no longer empty and contains the instructions above.


4. Build the Docker Image
   Build the image using the Dockerfile in your current directory:

```Shell
docker build -t java-docker-app:latest .
```

Verification: Run docker images and confirm java-docker-app appears with the latest tag.

5. Run and Verify the Container (Optional Test)
   Start a container from your newly built image to verify the application deploys cleanly:

```Shell
docker run -d -p 8080:8080 --name java-app-test java-docker-app:latest
```

Verification: Run docker ps to see the container running, and test the endpoint with curl -I http://localhost:8080.

### Jenkins Prerequisites Checklist

1. **Tools (`Manage Jenkins` → `Tools`):** Configure a JDK 21 installation named `JDK-21` and a Maven 3.9+ installation named `Maven-3.9` (or update the `tools` block names to match your existing setup).
2. **Credentials (`Manage Jenkins` → `Credentials`):** Add a *Username with password* credential with ID `dockerhub-credentials` (or swap `DOCKER_CRED_ID` if you are pushing to AWS ECR, ACR, or a private registry).
3. **Agent Permissions:** Ensure the `jenkins` user on the build agent belongs to the `docker` group (`usermod -aG docker jenkins`) so `docker build` and `docker run` execute without `sudo`.

### What happens in the `src` folder?

Because this project was generated from the standard `maven-archetype-webapp` (as noted in the [README.md](https://github.com/BhavaniShekhar/Jenkins_Integrations/tree/master/java-tomcat-sample-docker#readme)), the [src/main/webapp](https://github.com/BhavaniShekhar/Jenkins_Integrations/tree/master/java-tomcat-sample-docker/src/main/webapp) directory only contains static/JSP boilerplate (`index.jsp` and `WEB-INF/web.xml`) and  **no compiled `.java` source classes** .

**[Dockerfile](https://github.com/BhavaniShekhar/Jenkins_Integrations/blob/master/java-tomcat-sample-docker/Dockerfile):**

* Base images from Tomcat latest stable version 10+. To use this base image to a maintained tag such as `tomcat:10.1-jdk21-temurin`

**[pom.xml](https://github.com/BhavaniShekhar/Jenkins_Integrations/blob/master/java-tomcat-sample-docker/pom.xml):**

* **Compiler target:** Older `maven-archetype-webapp` POMs default to `1.5` or `1.7` (`-source`/`-target`), which modern `javac` (Java 21+) has dropped support for. Set `<maven.compiler.release>21</maven.compiler.release>` (or `17`/`25`) and update `maven-compiler-plugin` to `3.13.0+` and `maven-war-plugin` to `3.4.0+`.
* **`webapp-runner` version:** The README specifies `8.5.11.3` (Tomcat 8.5, which reached End-of-Life in 2024 and breaks on newer JDK reflection rules). Upgrade `com.heroku:webapp-runner` (or `com.github.jsimone:webapp-runner`) to `9.0.x` or `10.1.x`.

## Walk Through Pipeline Jobs

To connect your `java-docker-deploy` repository to Jenkins, create three **Pipeline** jobs using the **Pipeline script from SCM** option:

* `java-docker-deploy-dev` uses `ci/Jenkinsfile.dev` and builds/tests the application without pushing to Docker Hub.
* `java-docker-deploy-qa` uses `ci/Jenkinsfile.qa` and pushes the tested QA image to Docker Hub.
* `java-docker-deploy-prod` uses `ci/Jenkinsfile.prod`, scans an immutable QA image with Trivy, and promotes it only when no HIGH or CRITICAL vulnerabilities are found.

Make sure your populated `Dockerfile`, `ci/Jenkinsfile.dev`, `ci/Jenkinsfile.qa`, and `ci/Jenkinsfile.prod` are committed and pushed to your GitHub repository before running the jobs.

 **1.Create a New Pipeline Item:** 

**Jenkins Dashboard.** Log in to your Jenkins UI and click **New Item** in the top-left menu. Enter a job name (such as `java-docker-deploy`), select **Pipeline** from the list of project types, and click  **OK** .

*Verification:* Jenkins opens the job configuration screen showing tabs for General, Triggers, Advanced Project Options, and Pipeline.

 **2.Select Pipeline Script from SCM:** 

**Pipeline Section.** Scroll down to the **Pipeline** section at the bottom of the configuration page. Click the **Definition** dropdown menu and change it from *Pipeline script* to  **Pipeline script from SCM** .

*Verification:* An **SCM** dropdown field appears directly below the Definition selector.

 **3.Configure the GitHub Repository:** 

**SCM Settings.** 

In the **SCM** dropdown, select  **Git** . Paste your GitHub repository URL (e.g., `[https://github.com/your-username/java-docker-deploy.git](https://github.com/your-username/java-docker-deploy.git)`) into the **Repository URL** field. If the repository is private, click **Add** next to **Credentials** to supply your GitHub username and Personal Access Token.

*Verification:* No red error banner appears beneath the Repository URL field after clicking outside the input box.

 **4.Verify the Branch and Script Path:** 

**Branches & Script Path.** Under **Branches to build**, check the **Branch Specifier** field and ensure it matches the branch for that pipeline. Set **Script Path** to `ci/Jenkinsfile.dev` for the developer job, `ci/Jenkinsfile.qa` for the QA job, or `ci/Jenkinsfile.prod` for the production job. Click **Save**.

*Verification:* Jenkins redirects you to the main `java-docker-deploy` project dashboard.

 **5.Trigger and Monitor the First Build:** 

**Project Dashboard.** Click **Build Now** in the left sidebar. Once the build appears under  **Build History** , click the build number (e.g., `#1`) and select **Console Output** to watch Jenkins clone the repo, run `mvn clean package`, and build the Docker image.

*Verification:* The console log ends with `Finished: SUCCESS` and all stages in the Stage View turn green.

### Production Promotion

Run the production job with the exact immutable QA tag produced by the QA job, for example `42-a1b2c3d`. The production pipeline:

1. Pulls the selected QA image.
2. Runs Trivy against the image and fails on any HIGH or CRITICAL vulnerability.
3. Archives `trivy-results.json` as build evidence.
4. Tags and pushes `prod-<QA_IMAGE_TAG>` only when the scan succeeds.

The production job requires Docker access, outbound access to Docker Hub, and the `dockerhub-credentials` Jenkins credential. The Trivy image version is pinned in `TRIVY_IMAGE`; replace the tag with a digest in a hardened environment.
