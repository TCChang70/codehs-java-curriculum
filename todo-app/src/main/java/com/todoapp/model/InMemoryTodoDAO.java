package com.todoapp.model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Thread-safe in-memory implementation of TodoDAO.
 */
public class InMemoryTodoDAO implements TodoDAO {

    private final List<TodoItem> items = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    @Override
    public synchronized List<TodoItem> findAll() {
        return new ArrayList<>(items);
    }

    @Override
    public synchronized TodoItem findById(int id) {
        for (TodoItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    @Override
    public synchronized void add(TodoItem item) {
        item.setId(idGenerator.getAndIncrement());
        items.add(item);
    }

    @Override
    public synchronized void update(TodoItem updated) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == updated.getId()) {
                items.set(i, updated);
                return;
            }
        }
    }

    @Override
    public synchronized void delete(int id) {
        items.removeIf(item -> item.getId() == id);
    }
}
