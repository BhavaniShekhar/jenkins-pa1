
# Docker Compose for Jenkins

Here is a complete docker-compose.yml setup that builds a custom Jenkins image with the Docker CLI pre-installed, persists /var/jenkins_home on the host so your admin user and plugins survive restarts, and grants the jenkins user access to /var/run/docker.sock.

## Create a project directory with a Dockerfile and docker-compose.yml

Using a lightweight Dockerfile alongside docker-compose.yml ensures the docker CLI binary is baked into the image permanently, rather than disappearing whenever you run docker compose down or recreate the container:

```Shell
mkdir -p ~/jenkins-docker && cd ~/jenkins-docker
mkdir -p jenkins_home && chown -R 1000:1000 jenkins_home

cat << 'EOF' > Dockerfile
FROM jenkins/jenkins:lts
USER root
RUN curl -fsSL https://download.docker.com/linux/static/stable/x86_64/docker-27.5.1.tgz | tar -xz --strip-components=1 -C /usr/local/bin docker/docker
USER jenkins
EOF
```

Verification: Run ls -la ~/jenkins-docker and confirm Dockerfile exists and jenkins_home is owned by 1000:1000.

## Create the docker-compose.yml file

This configuration mounts ./jenkins_home for persistent state, mounts /var/run/docker.sock so pipelines can build Docker images, and dynamically adds the host's docker group ID via group_add so you don't hit socket permission errors:

```Shell
cat << 'EOF' > docker-compose.yml
services:
  jenkins:
    build: .
    container_name: jenkins
    restart: unless-stopped
    ports:
      - "8080:8080"
      - "50000:50000"
    volumes:
      - ./jenkins_home:/var/jenkins_home
      - /var/run/docker.sock:/var/run/docker.sock
    group_add:
      - "${DOCKER_GID}"
EOF
```

Verification: Run cat docker-compose.yml to ensure the file saved without formatting issues.

Remove any old jenkins container and launch with Docker Compose
Export the host's DOCKER_GID (or save it to a .env file so docker compose up -d works anytime without exporting variables) and start the stack:

```Shell
docker rm -f jenkins 2>/dev/null || true
echo "DOCKER_GID=$(stat -c '%g' /var/run/docker.sock)" > .env
docker compose up -d --build
```

Verification: Run docker exec jenkins docker ps—it should list the running jenkins container immediately with zero permission errors.

Retrieve your initial admin password and verify persistence
Print the setup password from your local ./jenkins_home folder:

```Shell
cat ./jenkins_home/secrets/initialAdminPassword
```

Verification: After completing the Setup Wizard and creating your admin user, run docker compose restart and refresh the browser—Jenkins will go straight to the login screen with your admin user, plugins, and jobs intact.
