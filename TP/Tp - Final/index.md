# Tp final : déploiement from scratch

Le but de ce TP est de préparer deux microservices pour qu'ils soient prêt à être déployés et monitorés.

Nous reprenons le code du tp3 (order-service et product-service)

## 1. Etude des sources et modifications

Etudier le code et l'adapter pour qu'il soit paramétrable en environnement.

Ajouter l'extension "smallrye-health".

## 2. Création des images docker

Ajouter l'extension quarkus pour les images docker.

Builder les images, et les mettre à disposition de minikube.

Nom et tag des images : `tp8/product-service:1.0.0` et `tp8/order-service:1.0.0`

## 3. Création d'un fichier de déploiement et déploiement dans kubernetes

Le fichier est donné, adapter le nom des images si besoin, et le nom de la variable d'environnement :

```yml
# Namespace applications
apiVersion: v1
kind: Namespace
metadata:
  name: tp8

---
# Déploiement pour notre application order service
apiVersion: apps/v1
kind: Deployment
metadata:
  namespace: tp8
  name: order-service-deployment
spec:
  replicas: 1
  selector:
    matchLabels:
      app: order-service
  template:
    metadata:
      labels:
        app: order-service
      annotations:
        prometheus.io/scrape: "true"
        prometheus.io/port: "8080"
        prometheus.io/path: "/q/metrics"
    spec:
      containers:
        - name: order-service
          image: tp8/order-service:1.0.0
          imagePullPolicy: Never
          ports:
            - containerPort: 8080
          env:
            - name: PRODUCT_SERVICE_URL
              value: "http://product-service:8080"
          readinessProbe:
            httpGet:
              path: /q/health/ready
              port: 8080
            initialDelaySeconds: 5
            periodSeconds: 10
          livenessProbe:
            httpGet:
              path: /q/health/live
              port: 8080
            initialDelaySeconds: 10
            periodSeconds: 15

---
# Déploiement pour notre application product service
apiVersion: apps/v1
kind: Deployment
metadata:
  namespace: tp8
  name: product-service-deployment
spec:
  replicas: 1
  selector:
    matchLabels:
      app: product-service
  template:
    metadata:
      labels:
        app: product-service
      annotations:
        prometheus.io/scrape: "true"
        prometheus.io/port: "8080"
        prometheus.io/path: "/q/metrics"
    spec:
      containers:
        - name: product-service
          image: tp8/product-service:1.0.0
          imagePullPolicy: Never
          ports:
            - containerPort: 8080
          readinessProbe:
            httpGet:
              path: /q/health/ready
              port: 8080
            initialDelaySeconds: 5
            periodSeconds: 10
          livenessProbe:
            httpGet:
              path: /q/health/live
              port: 8080
            initialDelaySeconds: 10
            periodSeconds: 15

---
# Service pour exposer le port de l'application order service
apiVersion: v1
kind: Service
metadata:
  namespace: tp8
  name: order-service
  labels:
    app: order-service
spec:
  selector:
    app: order-service
  ports:
    - name: http
      port: 8080
      targetPort: 8080
  type: NodePort

---
# Service pour exposer le port de l'application product service
apiVersion: v1
kind: Service
metadata:
  namespace: tp8
  name: product-service
  labels:
    app: product-service
spec:
  selector:
    app: product-service
  ports:
    - name: http
      port: 8080
      targetPort: 8080
  type: NodePort
```

Déployer ce fichier grâce à la commande `kubectl apply -f fichier.yml`

## 4. Vérification du fonctionnement et mise à l'échelle

Accéder aux logs de vos applications depuis le dashboard minikube.

Déclencher quelques requêtes pour générer des logs.

Modifier le fichier de description pour ajouter plus de réplicas (ou bien monter le nombre de réplicas depuis kubernetes dashboard)

## 5. Bonus : ajout de tolérance à la panne

Ajouter un circuit breaker pour pallier aux pannes de product-service, redéployer et simuler une panne.
