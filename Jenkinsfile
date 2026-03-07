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
    }

    post {
    success {
        mail to: "kakadiyaaman2004@gmail.com",
             subject: "SUCCESS: Scientific Calculator CI Pipeline",
             body: """

The Jenkins CI pipeline for the Scientific Calculator project has completed successfully.

Build Details:
Job Name      : ${env.JOB_NAME}
Build Number  : ${env.BUILD_NUMBER}
Build Status  : SUCCESS
Build URL     : ${env.BUILD_URL}

All automated unit tests passed and the latest code from the GitHub repository has been validated.

You can view the full build logs and test execution details at the link above.

"""
    }

    failure {
        mail to: "kakadiyaaman2004@gmail.com",
             subject: "FAILURE: Scientific Calculator CI Pipeline",
             body: """

The Jenkins CI pipeline for the Scientific Calculator project has FAILED.

Build Details:
Job Name      : ${env.JOB_NAME}
Build Number  : ${env.BUILD_NUMBER}
Build Status  : FAILURE
Build URL     : ${env.BUILD_URL}

One or more stages in the pipeline failed during execution.
Please review the console output at the link above to identify the cause of the failure.

"""
    }
}
}
