# TP7 : Définitions d'un endpoint health check personnalisé, recueil et affichage des données de télémétrie dans Prometheus

Le but de ce TP est de mettre en place une surveillance personalisée d'un microservice quarkus.

Vous travaillerez avec un seul microservice : `hello-service`, dont le code est fournit.

L'objectif est de :

- créer un endpoint de health check personnalisé
- distinguer les notions de liveness et readiness
- exposer des métriques applicatives
- exposer les métriques au format Prometheus
- démarrer un serveur Prometheus
- configurer Prometheus pour interroger `hello-service`
- visualiser et interroger les métriques collectées
- comprendre le principe de télémétrie dans une architecture cloud.

Le microservice exposera deux catégories d'informations :

```
Health
  |
  +-- Liveness
  +-- Readiness

Metrics
  |
  +-- HTTP requests
  +-- Application metrics
  +-- JVM metrics
```

## Configuration et démarrage du projet

Dans les sources du projet, ajouter les extensions nécessaires :

```bash
./mvnw quarkus:add-extension \
  -Dextensions="rest,smallrye-health,micrometer-registry-prometheus"
```

Démarrer le projet, avec `./mvnw quarkus:dev`, puis tester le webservice de base.

```bash
curl http://localhost:8080/hello
```

## Découvrir les endpoints de health check

Grâce à SmallRye Health, Quarkus expose automatiquement plusieurs endpoints.

Testez :

```bash
curl http://localhost:8080/q/health
# Liveness
curl http://localhost:8080/q/health/live
# Readiness
curl http://localhost:8080/q/health/ready
```

Observez les réponses JSON.

## Créer un health check personnalisé

Le health check devra vérifier que le service `hello-service` est correctement configuré.

Créez le fichier `HelloHealthCheck.java`, cette classe devra implémenter `HealthCheck` et avoir l'annotation `@Readiness`.

Ajouter un booléen dans `application.properties`, et récupérer sa valeur dans la classe `HelloHealthCheck` :

```ini
hello.service.enabled=true
```

Le résultat attendu lorsque le booléen est `true` :

```json
{
  "status": "UP",
  "checks": [
    {
      "name": "Service is up",
      "status": "UP"
    }
  ]
}
```

Le résultat attendu lorsque le booléen est `false` :

```json
{
  "status": "DOWN",
  "checks": [
    {
      "name": "Service is down",
      "status": "DOWN"
    }
  ]
}
```

Tester le health check

```bash
curl http://localhost:8080/q/health/ready
```

## Ajouter un health check de liveness

Créer le fichier `HelloLivenessCheck.java`, cette classe devra implémenter `HealthCheck` et avoir l'annotation `@Liveness`.

Récupérer la valeur du booléen précédement créé dans la classe `HelloLivenessCheck`.

Le résultat attendu lorsque le booléen est `true` :

```json
{
  "status": "UP",
  "checks": [
    {
      "name": "Service is alive",
      "status": "UP"
    }
  ]
}
```

Le résultat attendu lorsque le booléen est `false` :

```json
{
  "status": "DOWN",
  "checks": [
    {
      "name": "Service is dead",
      "status": "DOWN"
    }
  ]
}
```

## Découvrir les métriques

Ajoutez Micrometer et le registre Prometheus.

```bash
./mvnw quarkus:add-extension -Dextensions="io.quarkus:quarkus-micrometer-registry-prometheus"
```

Vérifiez que l'application expose bien des métriques :

```bash
curl http://localhost:8080/q/metrics
```

## Prometheus

Appelez plusieurs fois :

```bash
curl http://localhost:8080/hello
```

Par exemple :

```bash
#!/bin/bash
for i in {1..20}; do
  curl -s http://localhost:8080/hello > /dev/null
done
```

Puis consultez à nouveau :

```bash
curl http://localhost:8080/q/metrics
```

Répérer la métrique nommée `http_server_requests_seconds_count`

## Création d'une métrique applicative custom.

Créer une classe `TemperatureService.java` avec le code suivant :

```java
import java.util.Random;

import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import io.quarkus.runtime.Startup;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class TemperatureService {

    @Inject
    MeterRegistry meterRegistry;

    private Random ran = new Random();

    @Startup
    public void onStartup() {
        System.out.println("Temperature service created");

        // Création d'une gauge
        // Témpérature fictive, valeur => 0-100
        Gauge.builder("my_app_temperature", () -> ran.nextInt(100))
                .description("Température fictive")
                .register(meterRegistry);
    }
}
```

Vérifier que la valeur est bien remontée dans les métriques

```bash
curl -s http://localhost:8080/q/metrics | grep my_app_temperature
```

## Ajouter une métrique avec un label

Modifiez le code de `TemperatureService` pour ajouter des labels :

```java
Gauge.builder("my_app_temperature", () -> ran.nextInt(100))
        .tag("sensor", "CPU")
        .description("Température fictive du processeur")
        .register(meterRegistry);

Gauge.builder("my_app_temperature", () -> ran.nextInt(100))
        .tag("sensor", "RAM")
        .description("Température fictive de la RAM")
        .register(meterRegistry);

Gauge.builder("my_app_temperature", () -> ran.nextInt(100))
        .tag("sensor", "GPU")
        .description("Température fictive du GPU")
        .register(meterRegistry);
```

Vérifier avec la commande curl que les 3 métriques apparaissent.

### 1. Création de l'image docker pour le hello-service

Lancer ces commandes pour générer l'image docker du projet.

```bash
# Extension docker pour quarkus
./mvnw quarkus:add-extension -Dextensions="container-image-docker"

# Build de l'image (linux)
./mvnw clean package \
  -Dquarkus.container-image.build=true \
  -Dquarkus.container-image.group=tp \
  -Dquarkus.container-image.name=hello-service \
  -Dquarkus.container-image.tag=jvm

# Build de l'image (windows)
./mvnw package --define quarkus.container-image.build=true --define quarkus.container-image.group=tp --define quarkus.container-image.name=hello-service --define quarkus.container-image.tag=jvm
```

## Branchement sur Prometheus

Vous allez maintenant mettre en place un serveur Prometheus.

Nous déploierons le tout dans docker. Ouvrir et étudier le fichier `compose.yml`.

Lancer ensuite la stack docker :

```bash
docker compose up
```

Accéder à prometheus sur votre navigateur : http://localhost:9090/

Dans la barre de requête, entrez "my_app_temperature"

Vérifier que les données sont bien remontées dans prometheus.

## Déploiement dans kubernetes

Nous allons utiliser minikube pour démarrer un cluster kubernetes.

Installation et démarrage du cluster (linux):

```bash
##### LINUX #####
# Installation
mkdir -p ~/tmp
cd ~/tmp
curl -LO https://github.com/kubernetes/minikube/releases/latest/download/minikube-linux-amd64
sudo install minikube-linux-amd64 /usr/local/bin/minikube && rm minikube-linux-amd64
curl -LO "https://dl.k8s.io/release/$(curl -L -s https://dl.k8s.io/release/stable.txt)/bin/linux/amd64/kubectl"
minikube start
chmod +x ./kubectl
mv ./kubectl ./k

# Vérificartions
./k get nodes
./k get pods -A
minikube status
```

Version windows

```bash
##### WINDOWS #####
# Installation
choco install kubernetes-cli
choco install minikube
minikube start --driver=hyperv
# vérif
minikube status
kubectl get nodes
kubectl get pods -A
```

Dashboard du cluster

```bash
# Installe le dashboard et ouvre votre navigateur web.
minikube dashboard
```

Installation du metric server

```bash
# Installation
minikube addons enable metrics-server

# Vérification
kubectl get pods -A
```

Mise à disposition de l'image `tp/hello-service:jvm` dans minikube.

```bash
# Envoi de l'image dans minikube
minikube image load tp/hello-service:jvm

# Vérification
minikube image ls
```

Lancer l'application et prometheus dans minikube

```bash
kubectl apply -f complete-stack.yml
```

Pour tout détruire

```bash
kubectl delete -f complete-stack.yml
```

Récupérer l'ip de minikube et le port des services de l'application et de prometheus :

```bash
minikube ip
kubectl get svc -A
```

Par exemple pour notre application : http://192.168.49.2:32580/hello

Ouvrir le dashboard minikube et inspecter les healthcheck de l'application hello-service.
