pipeline {
    agent any

    tools {
        maven 'Maven'
    }

    stages {
        stage('Validate') {
            steps {
                sh 'mvn validate'
            }
        }

        stage('Build and Test') {
            steps {
                sh 'mvn clean package'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
    }
}