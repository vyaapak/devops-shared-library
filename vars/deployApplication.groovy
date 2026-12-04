
def call(String appName, String version, String targetEnv) {

    def environments = ['DEV', 'QA', 'PROD']

    def configuration = [
        DEV : [namespace: 'development', replicas: 1],
        QA  : [namespace: 'testing', replicas: 2],
        PROD: [namespace: 'production', replicas: 3]
    ]

    if (!environments.contains(targetEnv)) {
        error "Invalid environment: ${targetEnv}"
    }

    def config = configuration[targetEnv]

    echo "Application: ${appName}"
    echo "Version: ${version}"
    echo "Environment: ${targetEnv}"
    echo "Kubernetes Namespace: ${config.namespace}"
    echo "Replicas: ${config.replicas}"

    echo "Simulating deployment to ${targetEnv}"
}
