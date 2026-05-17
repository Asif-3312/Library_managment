package com.Dinesh.LibraryManagementSystem.Controllers;

import com.Dinesh.LibraryManagementSystem.Entitys.Author;
import com.Dinesh.LibraryManagementSystem.Services.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/author")
public class AuthorController {


    @Autowired
    private AuthorService authorService;


    @PostMapping("/addAuthor")
    private Author addAuthor(@RequestBody Author author){
        return authorService.addAuthor(author);
    }

//    @PostMapping("/addAuthorWithBooks")
//    private Author addAuthorWithBooks(@RequestBody Author author){
//        return authorService.saveAuthorWithBooks(author);
//    }
}
