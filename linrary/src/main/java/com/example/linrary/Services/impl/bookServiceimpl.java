package com.example.linrary.Services.impl;

import com.example.linrary.Entities.bookEntity;
import com.example.linrary.Repository.bookRepository;
import com.example.linrary.Services.bookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;
import java.util.Optional;

@Service
public class bookServiceimpl implements bookService {
    @Autowired
    private  bookRepository  bookRepository;

    @Override
    public bookEntity createbookentity(bookEntity book)
    {

        bookRepository.findByIsbn(book.getIsbn())
                .ifPresent(u -> {
                    throw new RuntimeException("A book with this ISBN already exists.");
                });
        int currentYear = Year.now().getValue();
        if (book.getYear() > Year.now().getValue()) {
            throw new IllegalArgumentException("Publication year cannot be in the future.");
        }
        return bookRepository.save(book);
    }

    @Override
    public List<bookEntity> getAllbooks() {
        return  bookRepository.findAll();
    }

    @Override
    public bookEntity getbookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

//    @Override
//    public bookEntity updatebookEntity(Long id, String available) {
//
//    }

    @Override
    public void deletebookById(Long id) {
        Optional<bookEntity> optionalBook = bookRepository.findById(id);

        if (optionalBook.isEmpty()) {
            throw new RuntimeException("Book with this ID does not exist.");
        }

        bookEntity book = optionalBook.get();

        if (!Boolean.TRUE.equals(book.getAvailable())) {
            throw new RuntimeException("Cannot delete a borrowed book");
        }

        bookRepository.deleteById(id);
    }

    @Override
    public bookEntity availableChange(Long id, Boolean available) {
        if (bookRepository.findById(id).isEmpty()) {
            throw new RuntimeException("Book with this ID does not exist.");
        }
        bookEntity existbook = bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book with this ID does not exist."));
        existbook.setAvailable(existbook.getAvailable());
        return bookRepository.save(existbook);
    }

}
