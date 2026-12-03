# TP4 : Mise en pratique des patterns de tolérance à la panne du standard MicroProfile

Le but de cet exercice est de découvrir les patterns de tolérance à la panne : `Retry`, `Timeout`, `Fallback` et `Circuit Breaker` avec SmallRye Fault Tolerance.

Nous reprenons les sources du TP précédent.

## Objectifs

Dans l'exercice précédent, `order-service` communiquait avec `product-service` au moyen d'une API REST.

Cette communication présente cependant un problème : **`order-service` dépend directement de la disponibilité de `product-service`**.

Que se passe-t-il si :

- `product-service` est temporairement indisponible ?
- le réseau est lent ?
- `product-service` met trop de temps à répondre ?
- les appels échouent plusieurs fois de suite ?

## 1. Mise en place de SmallRye Fault Tolerance

Ajoutez l'extension Fault Tolerance au `pom.xml` du projet `order-service`.

```xml
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-smallrye-fault-tolerance</artifactId>
</dependency>
```

## 2. Première protection : Retry

Modifiez la méthode `OrderService.getProduct` pour y ajouter l'annotation `@Retry`:

```java
import org.eclipse.microprofile.faulttolerance.Retry;

[...]

@Retry(maxRetries = 3)
public Product getProduct(Long productId) {
    return client.getProduct(productId);
}
```

L'appel initial est effectué normalement, en cas d'échec, Quarkus peut effectuer des tentatives supplémentaires.

Test d'une panne :

- Arrêtez temporairement `product-service`.
- Appelez /orders/1
- Observez le comportement de `order-service`.

Redémarrez ensuite `product-service` et répétez l'expérience.

Ajoutez un délai entre les tentatives :

```java
@Retry(maxRetries = 3, delay = 500)
```

# 3. Limiter la durée d'un appel avec Timeout

Imaginez que `product-service` soit disponible mais extrêmement lent.

Pour simuler une lenteur :

```java
try {
    // 4 seconds
    Thread.sleep(4000);
} catch (InterruptedException e) {
    e.printStackTrace();
}
```

Modifiez la méthode `OrderService.getProduct` pour y ajouter l'annotation `@Timeout`:

```java
import org.eclipse.microprofile.faulttolerance.Timeout;

@Timeout(2000)
public Product getProduct(Long productId) {
    return client.getProduct(productId);
}
```

L'appel est maintenant limité à 2 secondes.

Si `product-service` ne répond pas suffisamment rapidement, l'appel échoue.

## 4. Combiner Retry et Timeout

Tester la combinaison plusieurs stratégies :

```java
@Retry(maxRetries = 3, delay = 500)
@Timeout(2000)
public Product getProduct(Long productId) {
    return productClient.getProduct(productId);
}
```

# 5. Fournir une réponse de secours avec Fallback

Supposons maintenant que `product-service` soit complètement indisponible.

Même après plusieurs tentatives, l'appel échoue.

Créez une méthode de fallback dans `OrderService.java` :

```java
public Product getProductFallback(Long productId) {
    return new Product(productId, "Unknown product", 0, "Unknown");
}
```

Modifiez la méthode `OrderService.getProduct` pour y ajouter l'annotation `@Fallback`:

```java
@Fallback(fallbackMethod = "getProductFallback")
public Product getProduct(Long productId) {
    return client.getProduct(productId);
}
```

Tester.

# 7. Circuit Breaker

Imaginez que `product-service` soit complètement hors service.

Modifiez la méthode `OrderService.getProduct` pour y ajouter l'annotation `@CircuitBreaker`:

```java
import org.eclipse.microprofile.faulttolerance.CircuitBreaker;

@CircuitBreaker(requestVolumeThreshold = 4, failureRatio = 0.5, delay = 5000)
public Product getProduct(Long productId) {
    return client.getProduct(productId);
}
```
