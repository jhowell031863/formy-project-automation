pipeline {
  agent any
  stages {
    stage('git-fetch-tools') {
      steps {
        git(url: 'git@bitbucket.org:zoll-act/thor_test_tools_server.git', branch: 'master', credentialsId: 'jhowell_ssh_key', poll: true)
      }
    }

  }
}