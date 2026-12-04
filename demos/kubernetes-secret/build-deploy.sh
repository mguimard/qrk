#!/bin/bash

# create secret variable
kubectl create secret generic my-secret-var --from-literal=DB_PASSWORD=supersecret
kubectl create secret generic my-secret-file --from-file=./credentials.json

# Build docker image
./mvnw clean package \
  -Dquarkus.container-image.build=true \
  -Dquarkus.container-image.group=docdoku-demo \
  -Dquarkus.container-image.name=kubernetes-secret \
  -Dquarkus.container-image.tag=1.0.0

# Push to minikube
minikube image load docdoku-demo/kubernetes-secret:1.0.0

# Deploy on kubernetes
kubectl apply -f deployment.yml
