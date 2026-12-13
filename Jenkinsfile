pipeline {
    agent any
    stages{
        stage('Clone'){
            steps{
                git branch : 'main' ,
                url : 'https://github.com/PURNA-7/cicd.git'
            }
        }
        stage('Build'){
            steps{
                sh 'javac Hello.java'
                echo 'Bulid sucessfully'
            }
        }
        stage('run'){
            steps{
                sh 'java Hello'
                echo 'Excutes sucessfully'
            }
        }
        stage('completed'){
            steps{
                echo 'Completed the grovy script in declarative pipe line'
            }
        }
    }
}\
