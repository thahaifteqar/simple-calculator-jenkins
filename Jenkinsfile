pipeline {
    agent any

    tools {
    jdk 'CalculatorJDK'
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