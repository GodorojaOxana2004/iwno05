pipeline {
    agent { label 'ansible' }

    stages {
        stage('Checkout') {
            steps {
                // В реальном проекте тут git checkout, для лабы файлы проброшены
                echo 'Checking out code...'
            }
        }
        stage('Run Ansible Playbook') {
            steps {
                dir('/etc/ansible_playbooks') {
                    sh 'chmod 600 /home/jenkins/.ssh/id_rsa'
                    sh 'ansible-playbook -i hosts.ini setup_test_server.yml --private-key /home/jenkins/.ssh/id_rsa'
                }
            }
        }
    }
}