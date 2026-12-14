
Login your GitHub account (If you do not have one, please create it before you continue the following steps).

Step1: Create a new public repository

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
