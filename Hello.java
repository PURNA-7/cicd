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
