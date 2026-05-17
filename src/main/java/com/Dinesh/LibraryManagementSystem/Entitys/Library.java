package com.Dinesh.LibraryManagementSystem.Entitys;


import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Library {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "library_name")
    private String libraryName;
    private String librarian;



    @ManyToMany
    @JoinTable(
            joinColumns = @JoinColumn(name="libraryId"),
            inverseJoinColumns = @JoinColumn(name="bookId")
    )
    private List<Book> books=new ArrayList<>();
}
