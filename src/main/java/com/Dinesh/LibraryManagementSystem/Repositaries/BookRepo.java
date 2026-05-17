package com.Dinesh.LibraryManagementSystem.Repositaries;

import com.Dinesh.LibraryManagementSystem.Entitys.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepo extends JpaRepository<Book,Long> {
    boolean existsByBookName(String bookName);
}
