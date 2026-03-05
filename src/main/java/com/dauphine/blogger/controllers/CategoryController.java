package com.dauphine.blogger.controllers;

import com.dauphine.blogger.dto.CategoryRequestDto;
import com.dauphine.blogger.models.Category;
import com.dauphine.blogger.models.Post;
import com.dauphine.blogger.services.CategoryService;
import com.dauphine.blogger.services.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/categories")
@Tag(name = "Categories API", description = "CRUD endpoints for categories")
public class CategoryController {

    private final CategoryService categoryService;
    private final PostService postService;

    public CategoryController(CategoryService categoryService, PostService postService) {
        this.categoryService = categoryService;
        this.postService = postService;
    }

    @GetMapping
    @Operation(summary = "Retrieve all categories (optional filter by name)")
    public List<Category> getAll(@RequestParam(required = false) String name) {
        return categoryService.getAll(name);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Retrieve a category by id")
    public Category getById(@PathVariable UUID id) {
        return categoryService.getById(id);
    }

    @PostMapping
    @Operation(summary = "Create a new category")
    public ResponseEntity<Category> create(@RequestBody CategoryRequestDto dto) {
        Category created = categoryService.create(dto.getName());
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing category (replace)")
    public Category update(@PathVariable UUID id, @RequestBody CategoryRequestDto dto) {
        return categoryService.update(id, dto.getName());
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Update part of an existing category")
    public Category patch(@PathVariable UUID id, @RequestBody CategoryRequestDto dto) {
        return categoryService.patch(id, dto.getName());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a category")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/posts")
    @Operation(summary = "Retrieve all posts for a category")
    public List<Post> getPostsByCategory(@PathVariable UUID id) {
        return postService.getByCategoryId(id);
    }
}