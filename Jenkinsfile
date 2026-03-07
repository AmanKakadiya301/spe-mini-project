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
                sh 'docker build -t scientific-calculator .'
            }
        }

        stage('Run Docker Container') {
            steps {
                sh 'docker run -d -p 8081:8080 scientific-calculator'
            }
        }
    }

    post {

        success {
            emailext(
                subject: "SUCCESS: Jenkins Build - Scientific Calculator",
                body: """
                The Jenkins pipeline completed successfully.

                Project: Scientific Calculator
                Build Number: ${BUILD_NUMBER}
                Job Name: ${JOB_NAME}

                View Build Logs:
                ${BUILD_URL}
                """,
                to: "kakadiyaaman2004@gmail.com"
            )
        }

        failure {
            emailext(
                subject: "FAILURE: Jenkins Build - Scientific Calculator",
                body: """
                The Jenkins pipeline has FAILED.

                Project: Scientific Calculator
                Build Number: ${BUILD_NUMBER}
                Job Name: ${JOB_NAME}

                Check the console logs:
                ${BUILD_URL}
                """,
                to: "kakadiyaaman2004@gmail.com"
            )
        }
    }
}