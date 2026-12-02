# TP 1 : Installation de l'environnement

## Installation

Installer :

- VSCode (dernière version) + extension quarkus (de Red Hat) https://code.visualstudio.com/
- Java 25 (ou 27) https://www.oracle.com/java/technologies/javase/jdk25-archive-downloads.html
- Curl (déjà présent dans la plupart des distributions linux) https://curl.se/download.html
- Firefox/Chrome
- Docker https://docs.docker.com/engine/install/

## Liste des commandes utiles pour la suite des TPs

### Générer un projet

Dans VSCode : `CTRL + MAJ + P` pour ouvrir la palette, puis chercher `generate a quarkus project`

### Lancer quarkus dev

Dans un terminal pour lancer le projet en mode dev :

```bash
./mvnw quarkus:dev
```

### Tester un webservice

Pour tester un webservice depuis un terminal :

```bash
curl localhost:8080/hello
```

### Lancer quarkus en mode debug

Pour lancer en mode debug dans VSCode : `CTRL + MAJ + P` puis chercher `Debug current Quarkus project`

Mettre un point d'arrêt : cliquer à gauche du numéro de ligne (pastille rouge).

### Lancer les tests

Pour lancer les tests, depuis le terminal de quarkus, taper "r" :

```bash
[...]
Press [e] to edit command line args (currently ''), [r] to resume testing, [o] Toggle test output, [:] for the terminal, [h] for more options>
```
