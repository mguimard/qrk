#!/usr/bin/env bash

set -x
set -e

./mvnw package \
  -Dquarkus.container-image.build=true \
  -Dquarkus.container-image.group=demo \
  -Dquarkus.container-image.name=hello-quarkus \
  -Dquarkus.container-image.tag=1.0.0

minikube image load demo/hello-quarkus:1.0.0

kubectl apply -f ./deployment.yml
