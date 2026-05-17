package com.Dinesh.LibraryManagementSystem.Repositaries;

import com.Dinesh.LibraryManagementSystem.Entitys.Library;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LibraryRepo extends JpaRepository<Library,Long> {

    @Transactional
    void deleteByLibraryName(String libraryName);

    Optional<Library> findByLibraryName(String libraryName);
}
