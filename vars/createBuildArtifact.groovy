
def call(String appName, String version) {

    echo "Creating build artifact for ${appName}"

    def content = """
Application=${appName}
Version=${version}
BuildNumber=${env.BUILD_NUMBER}
"""

    writeFile(
        file: 'build-info.txt',
        text: content
    )

    archiveArtifacts(
        artifacts: 'build-info.txt',
        fingerprint: true
    )

    echo 'Artifact created and archived'
}
