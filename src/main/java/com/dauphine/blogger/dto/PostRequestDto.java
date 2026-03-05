package com.dauphine.blogger.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class PostRequestDto {
    private String title;
    private String content;
    private LocalDateTime createdDate;
    private UUID categoryId;

    public PostRequestDto() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }

    public UUID getCategoryId() { return categoryId; }
    public void setCategoryId(UUID categoryId) { this.categoryId = categoryId; }
}