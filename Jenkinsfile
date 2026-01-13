
pipeline {
  agent any
  tools {
    jdk 'jdk17'
    maven 'maven3'
  }
  stages {
    stage('Checkout') {
      steps { checkout scm }
    }
    stage('Build & Test') {
      steps { sh 'mvn -q clean verify' }
    }
    stage('Package') {
      steps { sh 'mvn -q package' }
    }
  }
  post {
    always { archiveArtifacts artifacts: 'target/*.jar', fingerprint: true }
  }
}
