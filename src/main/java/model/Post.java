package com.novafeed.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data; // Provides getters, setters, toString, etc.

@Entity // Marks this class as a JPA entity (table in the DB)
@Data   // Lombok annotation
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String content;
    private String author;
    
    // Lombok handles constructors, getters, and setters
}