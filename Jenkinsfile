pipeline {
    agent any

    stages {

        stage('Clone Repository') {
            steps {
                git branch: 'main', url: 'https://github.com/AmanKakadiya301/spe-mini-project.git'
            }
        }

        stage('Build Maven Project') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('Run Unit Tests') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Build Docker Image') {
            steps {
                sh 'docker build -t amankakadiya301/scientific-calculator:latest .'
            }
        }

        stage('Push Docker Image') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-creds',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {

                    sh '''
                    echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                    docker push amankakadiya301/scientific-calculator:latest
                    docker logout
                    '''
                }
            }
        }

        stage('Deploy with Ansible') {
            steps {
                sh '''
                ansible-playbook deploy.yml -i inventory.ini
                '''
            }
        }
    }

    post {
        success {
            mail to: "kakadiyaaman2004@gmail.com",
            subject: "SUCCESS: Scientific Calculator CI/CD Pipeline",
            body: """

The Jenkins CI/CD pipeline completed successfully.

Project: Scientific Calculator

Job Name: ${env.JOB_NAME}
Build Number: ${env.BUILD_NUMBER}
Status: SUCCESS

Docker image built and pushed successfully.
Application deployed using Ansible.

Build Logs:
${env.BUILD_URL}

"""
        }

        failure {
            mail to: "kakadiyaaman2004@gmail.com",
            subject: "FAILURE: Scientific Calculator CI/CD Pipeline",
            body: """

The Jenkins CI/CD pipeline has FAILED.

Project: Scientific Calculator

Job Name: ${env.JOB_NAME}
Build Number: ${env.BUILD_NUMBER}
Status: FAILURE

Please check the Jenkins console output:

${env.BUILD_URL}

"""
        }
    }
}
