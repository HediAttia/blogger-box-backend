package com.dauphine.blogger.services;

import com.dauphine.blogger.dto.PostRequestDto;
import com.dauphine.blogger.models.Category;
import com.dauphine.blogger.models.Post;
import com.dauphine.blogger.repositories.CategoryRepository;
import com.dauphine.blogger.repositories.PostRepository;
import org.springframework.stereotype.Service;
import com.dauphine.blogger.exceptions.CategoryNotFoundException;
import com.dauphine.blogger.exceptions.PostNotFoundException;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;

    public PostService(PostRepository postRepository, CategoryRepository categoryRepository) {
        this.postRepository = postRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Post> getAllOrderedOrFiltered(String value) {
        if (value != null && !value.isBlank()) {
            return postRepository.findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(value, value);
        }
        return postRepository.findAll().stream()
                .sorted(Comparator.comparing(Post::getCreatedDate).reversed())
                .toList();
    }

    public List<Post> getByCategoryId(UUID categoryId) {
        return postRepository.findByCategory_Id(categoryId);
    }

    public Post create(PostRequestDto dto) {
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + dto.getCategoryId()));

        Post p = new Post();
        p.setId(UUID.randomUUID());
        p.setTitle(dto.getTitle());
        p.setContent(dto.getContent());
        p.setCreatedDate(dto.getCreatedDate());
        p.setCategory(category);

        return postRepository.save(p);
    }

    public Post update(UUID id, PostRequestDto dto) {
        Post existing = getOrThrow(id);

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException(
                        "Category not found with id: " + dto.getCategoryId()
                ));

        existing.setTitle(dto.getTitle());
        existing.setContent(dto.getContent());
        existing.setCreatedDate(dto.getCreatedDate());
        existing.setCategory(category);

        return postRepository.save(existing);
    }

    public void delete(UUID id) {
        Post existing = getOrThrow(id);
        postRepository.delete(existing);
    }

    private Post getOrThrow(UUID id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException("Post not found with id: " + id));
    }
    public Post getById(UUID id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException("Post not found with id: " + id));
    }
}