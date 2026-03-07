pipeline {

    agent any

    environment {
        IMAGE_NAME = "scientific-calculator"
        CONTAINER_NAME = "calculator-container"
    }

    tools {
        maven 'Maven'
        jdk 'JDK17'
    }

    stages {

        stage('Checkout Code') {
            steps {
                echo "Cloning repository from GitHub..."
                git branch: 'main',
                url: 'https://github.com/AmanKakadiya301/spe-mini-project.git'
            }
        }

        stage('Verify Environment') {
            steps {
                sh 'java -version'
                sh 'mvn -version'
                sh 'docker --version'
            }
        }

        stage('Clean Workspace') {
            steps {
                echo "Cleaning old builds..."
                sh 'mvn clean'
            }
        }

        stage('Compile Project') {
            steps {
                echo "Compiling Java project..."
                sh 'mvn compile'
            }
        }

        stage('Run Unit Tests') {
            steps {
                echo "Running JUnit tests..."
                sh 'mvn test'
            }
        }

        stage('Package Application') {
            steps {
                echo "Packaging JAR file..."
                sh 'mvn package'
            }
        }

        stage('Build Docker Image') {
            steps {
                echo "Building Docker image..."
                sh 'docker build -t $IMAGE_NAME .'
            }
        }

        stage('Stop Previous Container') {
            steps {
                echo "Stopping existing container if running..."
                sh 'docker stop $CONTAINER_NAME || true'
                sh 'docker rm $CONTAINER_NAME || true'
            }
        }

        stage('Deploy Container') {
            steps {
                echo "Deploying new Docker container..."
                sh 'docker run -d --name $CONTAINER_NAME $IMAGE_NAME'
            }
        }

    }

    post {

        success {
            echo "Pipeline executed successfully!"
        }

        failure {
            echo "Pipeline failed. Check logs."
        }

        always {
            echo "Pipeline finished."
        }
    }

}
