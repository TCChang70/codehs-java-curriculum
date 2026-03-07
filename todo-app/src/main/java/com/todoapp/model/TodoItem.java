package com.todoapp.model;

import java.util.Date;

/**
 * Model class representing a single todo item.
 */
public class TodoItem {

    private int id;
    private String title;
    private String description;
    private boolean completed;
    private Date createdAt;

    public TodoItem() {
        this.createdAt = new Date();
        this.completed = false;
    }

    public TodoItem(int id, String title, String description) {
        this();
        this.id = id;
        this.title = title;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public Date getCreatedAt() {
        return createdAt != null ? new Date(createdAt.getTime()) : null;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt != null ? new Date(createdAt.getTime()) : null;
    }
}
