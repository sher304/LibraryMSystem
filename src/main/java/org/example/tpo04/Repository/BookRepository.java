package org.example.tpo04.Repository;

import org.example.tpo04.Model.Book;
import org.springframework.data.repository.CrudRepository;


public interface BookRepository extends CrudRepository<Book, Integer> {
}