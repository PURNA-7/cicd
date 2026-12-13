pipeline {
    agent any

    stages {
        stage('Clone') {
            steps {
                echo 'Code cloned successfully'
            }
        }

        stage('Compile') {
            steps {
                sh 'javac src/Hello.java'
            }
        }

        stage('Execute') {
            steps {
                sh 'java -cp src Hello'
            }
        }
    }
}
