package com.Dinesh.LibraryManagementSystem.Entitys;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    private String dob;


    @ManyToMany(mappedBy = "authors",cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JsonIgnore
    private List<Book> books=new ArrayList<>();

}
