Jenkins installation on Ubuntu playground on Killercoda 1 hour machine. here step-by-step reference guide for installing and running Jenkins on an Ubuntu 24.04 Killercoda playground (including the updated 2026 GPG key).

1. Install Java (Required Prerequisite)
   Update the package index and install OpenJDK 21:

```Shell
apt update && apt install -y fontconfig openjdk-21-jre
Verify: java -version
```

2. Add the Jenkins Repository & 2026 Key
   Download the current signing key, dearmor it, and register the Jenkins apt repository:

```Shell
mkdir -p /usr/share/keyrings
curl -fsSL https://pkg.jenkins.io/debian-stable/jenkins.io-2026.key | gpg --dearmor --yes -o /usr/share/keyrings/jenkins-keyring.gpg
chmod 644 /usr/share/keyrings/jenkins-keyring.gpg
echo "deb [signed-by=/usr/share/keyrings/jenkins-keyring.gpg] https://pkg.jenkins.io/debian-stable binary/" | tee /etc/apt/sources.list.d/jenkins.list > /dev/null
```


3. Install and Start Jenkins
Update apt with the new repository, install Jenkins, and start the background service:

```Shell
apt update && apt install -y jenkins
systemctl reset-failed jenkins
systemctl start jenkins
```


Verify: systemctl status jenkins (should show active (running)).

4. Unlock & Access the Web UI
   Print the initial administrator password:

```Shell
cat /var/lib/jenkins/secrets/initialAdminPassword
```

Expose Port 8080 in Killercoda:

Click the hamburger menu (≡) in the top-right corner of the Killercoda interface.

Select Traffic / Ports.

Click port 8080 under Common Ports.
