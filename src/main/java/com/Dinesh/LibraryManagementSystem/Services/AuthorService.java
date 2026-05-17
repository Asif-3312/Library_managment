package com.Dinesh.LibraryManagementSystem.Services;

import com.Dinesh.LibraryManagementSystem.Entitys.Author;
import com.Dinesh.LibraryManagementSystem.Entitys.Book;
import com.Dinesh.LibraryManagementSystem.Repositaries.AuthorRepo;
import com.Dinesh.LibraryManagementSystem.Repositaries.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;

@Service
public class AuthorService {


    @Autowired
    private AuthorRepo authorRepo;


    @Autowired
    private BookRepo bookRepo;

    public Author addAuthor(Author author) {
        if (author.getBooks() != null) {
            for (Book book : author.getBooks()) {
                if (book.getAuthors() == null) {
                    book.setAuthors(new ArrayList<>());
                }
                if (!book.getAuthors().contains(author)) {
                    book.getAuthors().add(author);
                }
                if (!author.getBooks().contains(book)) {
                    author.getBooks().add(book);
                }

                // Save owning side to persist join table update
                bookRepo.save(book);
            }
        }
        return authorRepo.save(author);
    }







}
