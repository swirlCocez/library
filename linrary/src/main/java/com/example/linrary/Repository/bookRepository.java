package com.example.linrary.Repository;


import com.example.linrary.Entities.bookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface bookRepository extends JpaRepository<bookEntity, Long> {
    Optional<bookEntity> findById(Long id);
    Optional<bookEntity> findByIsbn(String isbn);
    Optional<bookEntity> findByAvailable(Boolean available);

}
