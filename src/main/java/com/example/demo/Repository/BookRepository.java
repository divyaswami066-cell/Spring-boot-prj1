
package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.BookEntity;

@Repository
public interface BookRepository
        extends JpaRepository<BookEntity, Integer> {

    List<BookEntity> findByAuthorNameContainingIgnoreCase(
            String authorName);

    List<BookEntity> findByCategoryContainingIgnoreCase(
            String category);

    List<BookEntity> findByAvailableCopiesGreaterThan(Integer copies);

    List<BookEntity> findByAvailableCopies(Integer availableCopies);
}
