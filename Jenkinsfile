pipeline {
    agent any
    stages {
        stage('Checkout') { steps { checkout scm } }
        stage('Build') { steps { sh 'mvn clean package -DskipTests' } }
        stage('Test') { steps { sh 'mvn test' } }
        stage('Docker Build') { steps { sh 'docker build -t varsha/my-shop:1.0 .' } }
        stage('Docker Push') { steps { sh 'docker push varsha/my-shop:1.0' } }
        stage('Deploy') { steps { sh 'kubectl apply -f k8s/deployment.yaml' } }
    }
}
