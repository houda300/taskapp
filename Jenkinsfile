pipeline {
  agent any
  environment {
    IMAGE = "houda300/taskapp"
    TAG   = "${BUILD_NUMBER}"
    JAVA_HOME = "/usr/lib/jvm/java-17-openjdk-amd64"
    PATH = "/usr/lib/jvm/java-17-openjdk-amd64/bin:${env.PATH}"
  }
  stages {
    stage('Checkout') { steps { checkout scm } }
    stage('Build & Tests') { steps { sh 'mvn clean verify' } }
    stage('Docker Build') { steps { sh 'docker build -t $IMAGE:$TAG .' } }
    stage('Push Docker Hub') {
      steps {
        withCredentials([usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'U', passwordVariable: 'P')]) {
          sh 'echo $P | docker login -u $U --password-stdin'
          sh 'docker push $IMAGE:$TAG'
        }
      }
    }
    stage('Deploy K8s') {
      steps {
        sh 'kubectl set image deployment/taskapp taskapp=$IMAGE:$TAG'
        sh 'kubectl rollout status deployment/taskapp --timeout=180s'
      }
    }
  }
}
stage('Trivy Security Scan') {
            steps {
                sh 'trivy image --scanners vuln --pkg-types os --severity HIGH,CRITICAL --exit-code 1 houda300/taskapp:${BUILD_NUMBER}'
            }
        }
