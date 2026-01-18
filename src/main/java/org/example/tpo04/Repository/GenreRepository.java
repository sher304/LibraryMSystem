package org.example.tpo04.Repository;

import org.example.tpo04.Model.Genre;
import org.springframework.data.repository.CrudRepository;

public interface GenreRepository extends CrudRepository<Genre, Integer> {
}