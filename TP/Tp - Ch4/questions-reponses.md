# Q/A

## Retry

### 1. Quel problème `@Retry` permet-il de résoudre ?

`@Retry` permet de gérer certaines erreurs temporaires en effectuant automatiquement de nouvelles tentatives.

Il est particulièrement adapté aux problèmes transitoires de communication.

### 2. Pourquoi ne faut-il pas utiliser un nombre illimité de retries ?

Parce qu'une panne peut être durable.

Des retries trop nombreux peuvent :

- augmenter la charge du service distant ;
- ralentir les réponses ;
- provoquer une saturation ;
- amplifier une panne existante.

### 3. Quelle différence entre problème temporaire et panne durable ?

Un problème temporaire peut disparaître rapidement :

```
réseau perturbé
|
v
échec
|
v
quelques centaines de ms
|
v
fonctionnement normal
```

Une panne durable peut correspondre à :

```
service arrêté
base de données indisponible
configuration incorrecte
```

Dans ce cas, les retries ne suffisent pas.

---

# Timeout

### Pourquoi un timeout est-il nécessaire ?

Pour empêcher un service d'attendre indéfiniment une réponse d'un autre service.

Un appel distant doit avoir une durée maximale acceptable.

### Que se passe-t-il sans timeout ?

Une requête peut rester bloquée trop longtemps.

À grande échelle, plusieurs requêtes bloquées peuvent consommer les ressources disponibles et provoquer une dégradation générale du système.

---

# 20Fallback

### Qu'est-ce qu'une réponse dégradée ?

Une réponse dégradée est une réponse qui permet à l'application de continuer à fonctionner malgré l'indisponibilité d'une dépendance.

Dans notre exemple :

```
{
"id": 1,
"name": "Unknown product",
"price": 0
}
```

Elle ne contient pas toutes les informations réelles, mais permet au système de poursuivre son fonctionnement.

### Pourquoi ne faut-il pas utiliser systématiquement un fallback ?

Parce qu'un fallback peut masquer une erreur importante.

Par exemple, afficher :

```
Unknown product
```

alors que le produit existe réellement peut être trompeur.

Il faut donc déterminer fonctionnellement quelles situations peuvent être dégradées et lesquelles doivent générer une erreur.

---

# Circuit Breaker

### Quel problème résout le Circuit Breaker ?

Il évite de continuer à appeler massivement un service qui est déjà en panne.

Il permet donc de limiter la propagation d'une défaillance.

### Que signifie l'état `OPEN` ?

Le circuit considère que le service distant est défaillant.

Les appels sont alors bloqués ou court-circuités pendant la période configurée.

### Quel est le rôle de `HALF-OPEN` ?

Il permet de tester si le service distant est redevenu disponible.

Le système ne réactive donc pas immédiatement tous les appels.

---

# Architecture résiliente

Sans mécanisme de résilience :

```
Client
|
v
order-service
|
v
product-service
|
X
panne
```

La panne de `product-service` impacte directement `order-service`.

Avec les mécanismes de Fault Tolerance :

```
Client
|
v
order-service
|
v
Circuit Breaker
|
v
Retry
|
v
Timeout
|
v
product-service
|
X
panne
|
v
Fallback
|
v
réponse dégradée
```

Le système est alors capable de **tolérer certaines défaillances** sans nécessairement interrompre complètement le parcours utilisateur.

---

# Synthèse des mécanismes

| Mécanisme         | Problème traité      | Exemple                           |
| ----------------- | -------------------- | --------------------------------- |
| `@Retry`          | Échec temporaire     | Réessayer une requête             |
| `@Timeout`        | Service trop lent    | Abandonner après 2 secondes       |
| `@Fallback`       | Service indisponible | Fournir une réponse de secours    |
| `@CircuitBreaker` | Panne durable        | Arrêter temporairement les appels |

Ces mécanismes sont complémentaires.

Une architecture robuste ne consiste pas simplement à ajouter toutes les annotations possibles. Il faut choisir les mécanismes en fonction du comportement attendu du service et du contexte métier.
