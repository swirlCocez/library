package com.example.linrary.controllers;

import com.example.linrary.Entities.bookEntity;
import com.example.linrary.Services.bookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Users")
public class bookControllers {
    @Autowired
    private bookService bookService;

    @PostMapping
    public bookEntity createBook(@RequestBody bookEntity book) {
        return bookService.createbookentity(book);
    }

    @GetMapping
    public List<bookEntity> getAllBooks() {
        return  bookService.getAllbooks();
    }

    @GetMapping("/{id}")
    public bookEntity getBookById(@PathVariable Long id) {
        return bookService.getbookById(id);
    }

    @PatchMapping
    public bookEntity availableChange(@PathVariable Long id, @PathVariable Boolean available) {
        return bookService.availableChange(id,available);

    }

    @DeleteMapping("/{id}")
    public void deleteBookById(@PathVariable Long id) {
        bookService.deletebookById(id);
    }


}
