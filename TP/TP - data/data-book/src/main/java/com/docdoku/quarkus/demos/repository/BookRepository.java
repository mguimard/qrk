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

    @Query("where publicationYear = :year")
    List<Book> findByYear(int year);
}