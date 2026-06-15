pipeline {
    agent any

    tools {
        maven 'Maven'
        jdk 'JDK17'
    }

    environment {
        SONAR_PROJECT_KEY = 'cineverse'
        SONAR_HOST_URL    = 'http://localhost:9000'
        SONAR_TOKEN       = credentials('sonar-token')
        APP_NAME          = 'CineVerse'
    }

    stages {

        stage('Checkout') {
            steps {
                echo ' Clonando repositorio...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo ' Compilando proyecto con Maven...'
                sh 'mvn clean compile -DskipTests'
            }
        }

        stage('Test') {
            steps {
                echo '? Ejecutando pruebas unitarias (JUnit + Mockito)...'
                sh 'mvn test'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                    echo ' Resultados de pruebas publicados.'
                }
                failure {
                    echo ' Pruebas fallidas. Revisar reporte.'
                }
            }
        }

        stage('Scan - SonarQube') {
            steps {
                echo ' Analizando código con SonarQube...'
                sh """
                    mvn sonar:sonar \
                        -Dsonar.projectKey=${SONAR_PROJECT_KEY} \
                        -Dsonar.host.url=${SONAR_HOST_URL} \
                        -Dsonar.login=${SONAR_TOKEN} \
                        -Dsonar.java.coveragePlugin=jacoco \
                        -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                """
            }
        }

        stage('Package') {
            steps {
                echo ' Empaquetando aplicación (.war)...'
                sh 'mvn package -DskipTests'
            }
            post {
                success {
                    archiveArtifacts artifacts: 'target/*.war', fingerprint: true
                    echo ' Artefacto .war archivado correctamente.'
                }
            }
        }

        stage('Deploy') {
            steps {
                echo ' Desplegando en GlassFish/Payara...'
                sh """
                    cp target/*.war /opt/glassfish7/glassfish/domains/domain1/autodeploy/
                    echo 'Archivo .war copiado al directorio autodeploy de GlassFish.'
                """
            }
        }
stage('Scan - Checkmarx') {
    steps {
        echo ' Escaneo de vulnerabilidades...'
        sh 'mvn org.owasp:dependency-check-maven:check'
    }
    post {
        always {
            publishHTML([
                reportDir: 'target',
                reportFiles: 'dependency-check-report.html',
                reportName: 'OWASP Dependency Check'
            ])
        }
    }
}
    }

    post {
        success {
            echo ' Pipeline completado exitosamente.'
        }
        failure {
            echo ' El pipeline falló. Revisar los logs.'
        }
        always {
            echo ' Fin del pipeline de CineVerse.'
            cleanWs()
        }
    }
}
