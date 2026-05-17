package com.Dinesh.LibraryManagementSystem.Controllers;

import com.Dinesh.LibraryManagementSystem.Entitys.Library;
import com.Dinesh.LibraryManagementSystem.Services.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/library")
public class LibraryController {

    @Autowired
    private LibraryService libraryService;

    @PostMapping("/addLibrary")
    public Library add(@RequestBody Library library){
        return libraryService.addLibrary(library);
    }
    @DeleteMapping("/removeLibrary")
    public String delete(@RequestParam String name){
        return libraryService.removeLibrary(name);
    }
}
