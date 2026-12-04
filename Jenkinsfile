node {
    def mvnHome
    def readConfigFile

    stage('Getting latest Pulls') { // for display purposes
        // Get some code from a GitHub repository
        git 'https://github.com/mohammedtaher95/AIMTechAutomationPlayground'
        // Get the Maven tool.
        // ** NOTE: This 'M3' Maven tool must be configured
        // **       in the global configuration.
        mvnHome = tool 'MAVEN_HOME'

    }

    stage('Setting up Environment') { // for display purposes
        readConfigFile = readProperties file: 'src/main/resources/configurations.properties'
        readConfigFile.executionType = params.executionType


        writeConfig = readConfigFile.collect{"${it.key}=${it.value}"}.join('\n')
        writeFile file: 'src/main/resources/configurations.properties', text: writeConfig

        if (readConfigFile.executionType == "Remote") {
            if (isUnix()) {
                sh "docker-compose up -d"
            } else {
                bat("docker-compose up -d")
            }
        }
    }
    stage('Clean old Builds') {
        // Run the maven build
        withEnv(["MVN_HOME=$mvnHome"]) {
            if (isUnix()) {
                sh '"$MVN_HOME/bin/mvn" -Dmaven.test.failure.ignore clean'
            } else {
                bat(/"%MVN_HOME%\bin\mvn" -Dmaven.test.failure.ignore clean/)
            }
        }
    }
    stage('Run Tests') {
        // Run the maven build
        withEnv(["MVN_HOME=$mvnHome"]) {
            if (isUnix()) {
                sh '"$MVN_HOME/bin/mvn" -Dmaven.test.failure.ignore clean test -Dtest="${params.TESTS}"'
            } else {
                bat(/"%MVN_HOME%\bin\mvn" -Dmaven.test.failure.ignore clean test -Dtest="${params.TESTS}"/)
            }
        }
    }
    stage('Tear Down') {
        if (readConfigFile.executionType == "Remote") {
            if (isUnix()) {
                sh "docker-compose down"
            } else {
                bat("docker-compose down")
            }
        }
    }
    stage('Results') {
        allure includeProperties: false, jdk: '', results: [[path: 'target/allure-results']]
        // testNG()
    }
}
