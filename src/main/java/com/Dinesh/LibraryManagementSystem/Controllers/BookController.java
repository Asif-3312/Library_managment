package com.Dinesh.LibraryManagementSystem.Controllers;

import com.Dinesh.LibraryManagementSystem.Entitys.Book;
import com.Dinesh.LibraryManagementSystem.Services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;


    @PostMapping("/addBook")
    public Book saveBook(@RequestBody Book book) {
        return bookService.saveBook(book);
    }


    @GetMapping("/all")
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }


    @GetMapping("/page")
    public Page<Book> getBooksPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "bookName") String sortBy
    ) {
        return bookService.getBooksPaginated(page, size, sortBy);
    }


    @DeleteMapping("/{id}")
    public String deleteBookById(@PathVariable Long id) {
        bookService.deleteBookById(id);
        return "Book deleted with id: " + id;
    }
}
