package org.example.tpo04.Repository;

import org.example.tpo04.Model.Rental;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface RentalRepository extends CrudRepository<Rental, Long> {
    List<Rental> findByUser_Username(String username);
}