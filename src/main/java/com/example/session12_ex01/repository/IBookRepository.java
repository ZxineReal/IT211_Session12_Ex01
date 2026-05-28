package com.example.session12_ex01.repository;

import com.example.session12_ex01.model.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBookRepository extends JpaRepository<Book, Long> {
}
