package com.dauphine.blogger.models;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "category")
public class Category {

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    public Category() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}