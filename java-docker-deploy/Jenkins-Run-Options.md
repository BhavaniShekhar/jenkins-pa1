Docker is actually the fastest way to get Jenkins up and running—even faster than the native apt steps above or Kubernetes. If you are strictly comparing native apt (the steps above) vs. Kubernetes, the native apt steps are significantly faster for a single playground instance.

Speed & Effort Comparison

1. Docker (Fastest — ~30 seconds):
   If Docker is already installed, a single command pulls and starts Jenkins with Java bundled inside. No GPG keys, no apt updates, and no service configuration.

```
docker run -d \
  --name jenkins \
  --restart unless-stopped \
  -p 8080:8080 \
  -p 50000:50000 \
  -v jenkins_home:/var/jenkins_home \
  jenkins/jenkins:lts
```

* **Retrieve the initial administrator password**
  Wait ~15 seconds for Jenkins to initialize, then read the password directly from inside the running container:

  ```shell
  docker exec jenkins cat /var/jenkins_home/secrets/initialAdminPassword
  ```

  *(Alternatively, run `docker logs jenkins`—Jenkins prints the password surrounded by asterisks during its first boot.)*
* **Access the Web UI**
  Open `http://localhost:8080` (or expose port **`8080`** under **Traffic / Ports** in Killercoda) and paste the 32-character password.

2. Native apt Install (Second Fastest — ~2–3 minutes):
   Directly installs the package onto the host OS (the steps you just completed). It requires installing Java and adding a GPG key, so it takes a couple of minutes, though it uses fewer system resources than a cluster.
3. Kubernetes (Slowest Setup — ~5–15+ minutes):
   Spinning up a Kubernetes cluster (like Minikube or Kind), configuring PersistentVolumeClaims (PVCs) so Jenkins doesn't lose data on pod restarts, setting up RBAC permissions, and exposing the service via a NodePort or Ingress adds heavy overhead just to run one controller.

### When to Use Which

**Use Docker or Native apt:** When you want to quickly test pipelines, learn Jenkins, or run a single controller in a Killercoda playground.

**Use Kubernetes:** Only when you already have an active cluster and need dynamic, auto-scaling build agents (spinning up ephemeral pods for each build job and destroying them afterward) or production-grade self-healing.
