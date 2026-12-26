# CI/CD Pipeline Project — Varsha Parashar

Pipeline: Git -> Maven -> Jenkins -> Docker -> Kubernetes

## What it does
A simple Java Spring Boot app is built with Maven, tested and packaged by Jenkins, containerised with Docker, and deployed on Kubernetes.

## Files
- Dockerfile — container recipe
- Jenkinsfile — pipeline stages
- k8s/deployment.yaml — Kubernetes deployment + service
- App.java -Java app, built and Docker image created by GitHub Actions CI pipeline

## Pipeline stages
1. Checkout code from Git
2. Build with Maven (mvn clean package)
3. Build Docker image
4. Push image to Docker Hub
5. Deploy to Kubernetes
