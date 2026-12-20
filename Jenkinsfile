pipeline {
    agent any

    tools {
        maven 'maven-3'
    }

    environment {
        EC2_HOST = '13.233.147.87'
        EC2_USER = 'ec2-user'
        JAR_NAME = 'http-request-demo-0.0.1-SNAPSHOT.jar'
        SERVICE_NAME = 'http-request-demo'
        DEPLOY_PATH = '/home/ec2-user'
    }

    triggers {
       pollSCM('H/2 * * * *')
    }

    stages {
        stage('Build & Test') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar'
            }
        }

        stage('Deploy') {
            steps {
                withCredentials([
                    sshUserPrivateKey(
                        credentialsId: 'ec2-ssh-key',
                        keyFileVariable: 'SSH_KEY'
                    )
                ]) {
                    sh '''
                        scp -i "$SSH_KEY" \
                            "target/$JAR_NAME" \
                            "$EC2_USER@$EC2_HOST:$DEPLOY_PATH/$JAR_NAME.new"

                        ssh -i "$SSH_KEY" "$EC2_USER@$EC2_HOST" "
                            mv $DEPLOY_PATH/$JAR_NAME.new $DEPLOY_PATH/$JAR_NAME &&
                            sudo -n systemctl restart $SERVICE_NAME &&
                            sudo -n systemctl is-active $SERVICE_NAME
                        "
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Build and deployment successful!'
        }

        failure {
            echo 'Build or deployment failed!'
        }
    }
}