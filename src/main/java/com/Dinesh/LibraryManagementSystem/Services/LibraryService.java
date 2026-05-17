package com.Dinesh.LibraryManagementSystem.Services;

import com.Dinesh.LibraryManagementSystem.Entitys.Library;
import com.Dinesh.LibraryManagementSystem.Repositaries.LibraryRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LibraryService {
    @Autowired
    private LibraryRepo libraryRepo;



    public Library addLibrary(Library library){

        return libraryRepo.save(library);
    }
    @Transactional
    public String removeLibrary(String libraryName){
        Optional<Library> lib = libraryRepo.findByLibraryName(libraryName);
        if (lib.isPresent()) {
            libraryRepo.deleteByLibraryName(libraryName);
            return "deleted";
        }
        else{
            return "something went wrong";
        }
    }
}
