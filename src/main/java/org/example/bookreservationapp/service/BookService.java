package org.example.bookreservationapp.service;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.example.bookreservationapp.dao.entity.BookEntity;
import org.example.bookreservationapp.dao.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Getter
@Setter
@RequiredArgsConstructor
@Service
public class BookService {
    private final BookRepository repository;

    public BookEntity createBook(BookEntity book){
       return repository.save(book);
    }

    public List<BookEntity> getAllBooks(){
        return repository.findAll();
    }

    public BookEntity getBookById(Long id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
    }
    }

