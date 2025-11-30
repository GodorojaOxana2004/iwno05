pipeline {
    agent { label 'ansible' }
    stages {
        stage('Deploy') {
            steps {
                 // Пример использования модуля copy через ansible ad-hoc command или scp
                 sh 'scp -o StrictHostKeyChecking=no -i /home/jenkins/.ssh/id_rsa ./src/index.php ansible@test-server:/var/www/html/'
            }
        }
    }
}