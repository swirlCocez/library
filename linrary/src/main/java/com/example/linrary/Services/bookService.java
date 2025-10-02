package com.example.linrary.Services;


import com.example.linrary.Entities.bookEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface bookService {
    bookEntity createbookentity(bookEntity book);
    List<bookEntity> getAllbooks();
    bookEntity getbookById(Long id);
//    bookEntity updatebookEntity(Long id, String available);
    void deletebookById(Long id);
    bookEntity availableChange(Long id, Boolean available);
}
