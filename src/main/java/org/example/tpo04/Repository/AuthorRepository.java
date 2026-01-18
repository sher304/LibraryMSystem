package org.example.tpo04.Repository;

import org.example.tpo04.Model.Author;
import org.springframework.data.repository.CrudRepository;


public interface AuthorRepository extends CrudRepository<Author, Integer> {
}