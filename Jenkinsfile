pipeline {
    agent any
    tools {
        jdk 'Temurin-17'
        maven 'Maven-3'
    }
    options {
        timeout(time: 30, unit: 'MINUTES')
        ansiColor('xterm')
    }
    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build & Test') {
            steps {
                sh 'mvn -B clean test'
            }
            post {
                always {
                    archiveArtifacts artifacts: 'target/screenshots/**/*.png', allowEmptyArchive: true
                }
            }
        }
        stage('Report') {
            steps {
                publishHTML (target: [
                    reportDir: 'target/surefire-reports',
                    reportFiles: 'index.html',
                    reportName: 'Surefire Report'
                ])
            }
        }
    }
}
