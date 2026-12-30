
pipeline {
    agent any

    tools {
        jdk 'Java25'
        maven 'Maven3'
    }

    stages {
        stage('Git Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Run Automation Tests') {
            steps {
                bat 'mvn test'
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/TEST-*.xml'

            publishHTML(target: [
                reportName: 'Extent Automation Report',
                reportDir: 'reports',
                reportFiles: 'AutomationReport.html',
                keepAll: true,
                alwaysLinkToLastBuild: true,
                allowMissing: false
            ])
        }

        success {
            echo 'Automation Pipeline Executed Successfully!'
        }

        failure {
            echo 'Automation Pipeline Failed!'
        }
    }
}
