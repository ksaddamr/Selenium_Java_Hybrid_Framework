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
        }

        success {
            echo 'Automation Pipeline Executed Successfully!'
        }

        failure {
            echo 'Automation Pipeline Failed!'
        }
    }
}