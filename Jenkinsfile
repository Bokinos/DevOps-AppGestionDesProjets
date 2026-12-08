pipeline {
    agent any

    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }

    environment {
        DOCKER_IMAGE = 'azizbenamor30/studentmang-app'
    }

    stages {
        stage('Récupération du projet') {
            steps {
                checkout scm
            }
        }

        stage('Génération du livrable') {
            steps {
                dir('backend') {
                    sh 'mvn clean package -DskipTests'
                }
            }
        }
        stage('Tests unitaires') {
            steps {
                dir('backend') {
                    sh 'mvn test'
                }
            }
        }
        stage('Analyse SonarQube') {
                    steps {
                        withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                            dir('backend') {
                                sh '''
                                    mvn sonar:sonar \
                                    -Dsonar.projectKey=studentmang-app \
                                    -Dsonar.projectName=studentmang-app \
                                    -Dsonar.host.url=http://localhost:9000 \
                                    -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml \
                                    -Dsonar.token=$SONAR_TOKEN
                                '''
                            }
                        }
                    }
                }

        stage("Création de l'image Docker") {
            steps {
                dir('backend') {
                    sh 'docker build -t $DOCKER_IMAGE:latest .'
                }
            }
        }

        stage("Push de l'image sur Docker Hub") {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                                                  usernameVariable: 'DOCKER_USER',
                                                  passwordVariable: 'DOCKER_PASS')]) {
                    sh 'echo $DOCKER_PASS | docker login -u $DOCKER_USER --password-stdin'
                    sh 'docker push $DOCKER_IMAGE:latest'
                    sh 'docker logout'
                }
            }
        }
    }
}

  
