# TP Jakarta Data

L'objectif est de créer une mini-API REST de gestion de livres avec Quarkus et Jakarta Data pour découvrir les repositories, les opérations CRUD et les requêtes dérivées.

## 1. Préparer le projet

Créer un projet Quarkus, puis installer les extensions suivantes :

```bash
./mvnw quarkus:add-extension \
 -Dextensions="quarkus-rest-jsonb,quarkus-jdbc-postgresql,quarkus-hibernate-orm,quarkus-data-hibernate"
```

Ajouter la configuration du plugin maven-compiler-plugin dans votre `pom.xml`

```xml
<plugin>
    <artifactId>maven-compiler-plugin</artifactId>
    <version>${compiler-plugin.version}</version>
    <configuration>
        <parameters>true</parameters>
        <annotationProcessorPathsUseDepMgmt>true</annotationProcessorPathsUseDepMgmt>
        <annotationProcessorPaths>
            <path>
                <groupId>io.quarkus</groupId>
                <artifactId>quarkus-data-processor</artifactId>
            </path>
        </annotationProcessorPaths>
    </configuration>
</plugin>
```

Ajouter dans `src/main/resources/application.properties` :

```ini
quarkus.hibernate-orm.schema-management.strategy=drop-and-create
```

Créer le fichier import.sql (dans le dossier resources)

```sql
insert into book(id, title, author, publicationYear)
values
    (1,  'Book 1', 'Alice', 2002),
    (2,  'Book 2', 'Bob', 2003);
```

## 2. Créer l'entité `Book`

Créer `model/Book.java`.

```java
package com.docdoku.quarkus.demos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String title;

    public String author;

    public int publicationYear;
}
```

## 3. Créer le repository

Créer `repository/BookRepository.java`.

```java
package com.docdoku.quarkus.demos.repository;

import java.util.List;

import com.docdoku.quarkus.demos.model.Book;

import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Query;
import jakarta.data.repository.Repository;

@Repository
public interface BookRepository extends CrudRepository<Book, Long> {
    @Query("where author = :author")
    List<Book> findByAuthor(String author);
}
```

## 4. Exposer une API REST

Créer `resource/BookResource.java`.

```java
package com.docdoku.quarkus.demos.resource;

import java.util.List;

import com.docdoku.quarkus.demos.model.Book;
import com.docdoku.quarkus.demos.repository.BookRepository;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BookResource {

    @Inject
    BookRepository repository;

    @GET
    public List<Book> findAll() {
        return repository.findAll().toList();
    }

    @GET
    @Path("/author/{author}")
    public List<Book> findByAuthor(@PathParam("author") String author) {
        return repository.findByAuthor(author);
    }

    @POST
    public Response create(Book book) {
        Book saved = repository.insert(book);
        return Response.status(Response.Status.CREATED)
                .entity(saved)
                .build();
    }
}
```

## 5. Tester l'API

Démarrer l'application en mode développement :

```bash
./mvnw quarkus:dev
```

Créer un livre :

```bash
curl -XPOST http://localhost:8080/books \
  -H "Content-Type: application/json" \
  -d '{"title":"Dune","author":"Frank Herbert","publicationYear":1965}'
```

Lister les livres :

```bash
curl http://localhost:8080/books
```

Rechercher par auteur :

```bash
curl http://localhost:8080/books/author/Frank%20Herbert
```

## 6. Ajout de méthodes

- Ajouter `GET /books/{id}` pour récupérer un livre par identifiant.
- Ajouter `DELETE /books/{id}` pour supprimer un livre.
- Ajouter `GET /books/year/{year}` pour rechercher par année de publication.
- Retourner `404 Not Found` lorsqu'un livre n'existe pas.

## 7. Pagination

Ajouter plusieurs Book dans import.sql.

```sql
INSERT INTO book(id, title, author, publicationYear)
VALUES
    (1,  'Book 1',  'Alice', 2002),
    (2,  'Book 2',  'Bob', 2003),
    (3,  'Book 3',  'Charlie', 2004),
    (4,  'Book 4',  'David', 2005),
    (5,  'Book 5',  'Emma', 2006),
    (6,  'Book 6',  'Frank', 2007),
    (7,  'Book 7',  'Grace', 2008),
    (8,  'Book 8',  'Henry', 2009),
    (9,  'Book 9',  'Isabella', 2010),
    (10, 'Book 10', 'Jack', 2011),
    (11, 'Book 11', 'Kate', 2012),
    (12, 'Book 12', 'Liam', 2013),
    (13, 'Book 13', 'Mia', 2014),
    (14, 'Book 14', 'Noah', 2015),
    (15, 'Book 15', 'Olivia', 2016),
    (16, 'Book 16', 'Peter', 2017),
    (17, 'Book 17', 'Quinn', 2018),
    (18, 'Book 18', 'Rachel', 2019),
    (19, 'Book 19', 'Sam', 2020),
    (20, 'Book 20', 'Taylor', 2021),
    (21, 'Book 21', 'Uma', 2022),
    (22, 'Book 22', 'Victor', 2023),
    (23, 'Book 23', 'Wendy', 2024),
    (24, 'Book 24', 'Xavier', 2025),
    (25, 'Book 25', 'Yasmine', 2026),
    (26, 'Book 26', 'Zachary', 2027),
    (27, 'Book 27', 'Alice', 2028);
```

Avec l'aide de la javadoc : https://jakarta.ee/specifications/data/1.0/apidocs/jakarta.data/jakarta/data/page/PageRequest.html

- Retouner un maximum de 10 Book par page.
- Utiliser un query param dans la resource pour gérer le numéro page (page par défaut = 1)
