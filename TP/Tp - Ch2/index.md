# TP 2 : Prise en main de l’environnement et développement d’un premier microservice, expérimentation du livecoding, du débogage, du continuous testing

Le but de ce TP est de découvrir l’environnement de développement Quarkus avec un premier microservice REST.

## 1. Création du projet

Créez un nouveau projet Quarkus nommé tp2

Vous pouvez générer le projet depuis votre environnement de développement ou à l'aide de l'outil de génération de projets Quarkus.

- Identifier les principaux et fichiers du projet.
- Identifier le fichier de configuration de l'application.
- Identifier l'emplacement des classes de production.
- Identifier l'emplacement des classes de test.
- Démarrer l'application en mode développement.

## 2. Développement du premier endpoint REST

Créez une ressource REST accessible à l'adresse :

```
GET /hello
```

La réponse devra être :

```
Hello from Quarkus!
```

- Créer la ressource REST.
- Démarrer l'application en mode développement.
- Appeler l'endpoint avec un navigateur ou un outil HTTP (curl).
- Vérifier que la réponse obtenue correspond à celle attendue.

## 3. Expérimentation du live coding

Modifiez le message retourné par l'endpoint afin d'obtenir :

```
Hello from Quarkus live coding!
```

Appelez à nouveau l'endpoint sans redémarrer manuellement l'application.

Ajoutez un second endpoint :

```
GET /hello/{name}
```

Pour une requête telle que :

```
GET /hello/Alice
```

l'application devra retourner :

```
Hello Alice!
```

Testez ensuite plusieurs valeurs de name.

## 4. Débogage de l'application

Démarrez l'application Quarkus en mode développement avec la configuration permettant d'utiliser un débogueur Java.

Dans la méthode correspondant à l'endpoint /hello/{name}, placez un point d'arrêt sur la ligne qui construit le message de réponse.

Appelez ensuite :

```
GET /hello/Alice
```

Lorsque l'exécution est interrompue au niveau du point d'arrêt :

- examinez la valeur de la variable name
- avancez dans l'exécution avec les commandes du débogueur
- observez la valeur de retour de la méthode

## 5. Mise en place d'un test

Ajoutez un test permettant de vérifier le comportement de l'endpoint /hello.

Le test devra vérifier que l'appel :

```
GET /hello
```

retourne un code HTTP 200 et le contenu `Hello from Quarkus!.`

- Exécuter les tests.
- Vérifier que le test passe.
- Identifier les différentes parties du test.

## 6. Expérimentation du continuous testing

Quarkus permet d'exécuter automatiquement les tests pendant le développement.

Activez le continuous testing en mode développement.

Observez le résultat affiché par Quarkus lorsque les tests sont exécutés.

Modifiez ensuite le code de l'application afin de provoquer volontairement l'échec du test.

Par exemple, modifiez temporairement le message retourné :

```
return "Hello from Java!";
```

- Observer l'exécution automatique des tests.
- Identifier l'état de la suite de tests.
- Modifier le code pour provoquer un échec.
- Observer le résultat du continuous testing.
- Corriger le code.

Ajouter un test pour la ressource `/hello/{name}`.
