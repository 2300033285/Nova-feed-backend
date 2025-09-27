package com.novafeed.backend.repository;

import com.novafeed.backend.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
//Post is the Entity, Long is the type of the ID
public interface PostRepository extends JpaRepository<Post, Long> {
 // ...
}