pipeline {
    agent { 
        // Запускаем на агенте, где есть PHP (из 4-й лабы)
        label 'php-agent' 
    }

    stages {
        stage('Checkout') {
            steps {
                // В реальной жизни тут git checkout. 
                // Если файлы проброшены через volume, просто выводим сообщение.
                echo 'Получение кода проекта...'
                // git 'https://github.com/YOUR_REPO/php-project.git'
            }
        }

        stage('Install Dependencies') {
            steps {
                echo 'Установка зависимостей через Composer...'
                // Проверяем, есть ли composer, если нет - можно скачать, 
                // но лучше, чтобы он был в Dockerfile агента.
                sh 'composer install --prefer-dist --no-progress'
            }
        }

        stage('Run Tests') {
            steps {
                echo 'Запуск Unit-тестов...'
                // Запуск PHPUnit (путь может отличаться в зависимости от структуры проекта)
                sh './vendor/bin/phpunit tests/'
            }
        }
    }

    post {
        always {
            echo 'Этап тестирования завершен.'
        }
        success {
            echo 'Тесты пройдены успешно!'
        }
        failure {
            echo 'Тесты провалены!'
        }
    }
}