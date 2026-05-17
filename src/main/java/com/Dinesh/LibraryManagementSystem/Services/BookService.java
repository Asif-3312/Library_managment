package com.Dinesh.LibraryManagementSystem.Services;

import com.Dinesh.LibraryManagementSystem.Entitys.Author;
import com.Dinesh.LibraryManagementSystem.Entitys.Book;
import com.Dinesh.LibraryManagementSystem.Repositaries.AuthorRepo;
import com.Dinesh.LibraryManagementSystem.Repositaries.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private AuthorRepo authorRepo;

    public Book saveBook(Book book) {
        if (bookRepo.existsByBookName(book.getBookName())) {
            throw new RuntimeException("Book with this name already exists.");
        }

        if (book.getAuthors() != null && !book.getAuthors().isEmpty()) {
            List<Author> updatedAuthors = new ArrayList<>();

            for (Author author : book.getAuthors()) {
                Author existingAuthor = authorRepo.findByName(author.getName());
                if (existingAuthor != null) {
                    updatedAuthors.add(existingAuthor);
                } else {
                    Author savedAuthor = authorRepo.save(author);
                    updatedAuthors.add(savedAuthor);
                }
            }

            book.setAuthors(updatedAuthors);


            for (Author author : updatedAuthors) {
                if (!author.getBooks().contains(book)) {
                    author.getBooks().add(book);
                }
            }
        }

        return bookRepo.save(book);
    }



    public List<Book> getAllBooks() {
        return bookRepo.findAll(Sort.by(Sort.Order.asc("bookName")));
    }

    public Page<Book> getBooksPaginated(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        return bookRepo.findAll(pageable);
    }

    public void deleteBookById(Long id) {
        if (!bookRepo.existsById(id)) {
            throw new RuntimeException("Book with id " + id + " does not exist.");
        }
        bookRepo.deleteById(id);
    }
}
