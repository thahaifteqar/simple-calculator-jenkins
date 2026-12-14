pipeline {
    agent any

    tools {
        jdk 'CalculatorJDK'
        maven 'Maven'
    }

    environment {
    IMAGE = 'thahaifteqar/simple-calculator-jenkins:latest'
    PATH = "/Users/macbookpro/.docker/bin:${env.PATH}"
}

    stages {
        stage('Validate') {
            steps {
                sh 'mvn validate'
            }
        }

        stage('Build and Test') {
            steps {
                sh 'mvn -B clean package'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t "$IMAGE" .'
                sh 'docker run --rm "$IMAGE"'
            }
        }

        stage('Push to Docker Hub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_TOKEN'
                )]) {
                    sh '''
                        set +x
                        DOCKER_CONFIG="$(mktemp -d)"
                        export DOCKER_CONFIG
                        trap 'rm -rf "$DOCKER_CONFIG"' EXIT

                        printf '%s\\n' "$DOCKER_TOKEN" |
                            docker login --username "$DOCKER_USER" --password-stdin
                        docker push "$IMAGE"
                    '''
                }
            }
        }
    }
}