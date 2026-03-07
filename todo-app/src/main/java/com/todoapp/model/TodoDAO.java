package com.todoapp.model;

import java.util.List;

/**
 * DAO interface for TodoItem CRUD operations.
 */
public interface TodoDAO {

    /**
     * Returns all todo items.
     */
    List<TodoItem> findAll();

    /**
     * Returns the todo item with the given id, or null if not found.
     */
    TodoItem findById(int id);

    /**
     * Adds a new todo item.
     */
    void add(TodoItem item);

    /**
     * Updates an existing todo item.
     */
    void update(TodoItem item);

    /**
     * Deletes the todo item with the given id.
     */
    void delete(int id);
}
