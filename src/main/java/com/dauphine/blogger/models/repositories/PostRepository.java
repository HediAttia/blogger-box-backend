package com.dauphine.blogger.repositories;

import com.dauphine.blogger.models.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PostRepository extends JpaRepository<Post, UUID> {
    List<Post> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(String value1, String value2);

    // Pour "posts par catégorie" (via FK)
    List<Post> findByCategory_Id(UUID categoryId);
}