package com.todoapp;

import com.todoapp.model.InMemoryTodoDAO;
import com.todoapp.model.TodoItem;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

/**
 * Unit tests for InMemoryTodoDAO.
 */
public class InMemoryTodoDAOTest {

    private InMemoryTodoDAO dao;

    @Before
    public void setUp() {
        dao = new InMemoryTodoDAO();
    }

    @Test
    public void testAddAndFindAll() {
        TodoItem item = new TodoItem();
        item.setTitle("Test Todo");
        item.setDescription("Test Description");
        dao.add(item);

        List<TodoItem> all = dao.findAll();
        assertEquals(1, all.size());
        assertEquals("Test Todo", all.get(0).getTitle());
    }

    @Test
    public void testIdAutoIncrement() {
        TodoItem item1 = new TodoItem();
        item1.setTitle("First");
        dao.add(item1);

        TodoItem item2 = new TodoItem();
        item2.setTitle("Second");
        dao.add(item2);

        List<TodoItem> all = dao.findAll();
        assertEquals(2, all.size());
        assertTrue(all.get(1).getId() > all.get(0).getId());
    }

    @Test
    public void testFindById() {
        TodoItem item = new TodoItem();
        item.setTitle("Find Me");
        dao.add(item);

        int id = dao.findAll().get(0).getId();
        TodoItem found = dao.findById(id);
        assertNotNull(found);
        assertEquals("Find Me", found.getTitle());
    }

    @Test
    public void testFindByIdNotFound() {
        assertNull(dao.findById(9999));
    }

    @Test
    public void testUpdate() {
        TodoItem item = new TodoItem();
        item.setTitle("Original");
        dao.add(item);

        int id = dao.findAll().get(0).getId();
        item.setId(id);
        item.setTitle("Updated");
        item.setCompleted(true);
        dao.update(item);

        TodoItem updated = dao.findById(id);
        assertNotNull(updated);
        assertEquals("Updated", updated.getTitle());
        assertTrue(updated.isCompleted());
    }

    @Test
    public void testDelete() {
        TodoItem item = new TodoItem();
        item.setTitle("To Delete");
        dao.add(item);

        int id = dao.findAll().get(0).getId();
        dao.delete(id);

        assertTrue(dao.findAll().isEmpty());
        assertNull(dao.findById(id));
    }

    @Test
    public void testFindAllReturnsDefensiveCopy() {
        TodoItem item = new TodoItem();
        item.setTitle("Item");
        dao.add(item);

        List<TodoItem> list1 = dao.findAll();
        list1.clear();

        List<TodoItem> list2 = dao.findAll();
        assertEquals(1, list2.size());
    }

    @Test
    public void testDefaultCompletedIsFalse() {
        TodoItem item = new TodoItem();
        assertFalse(item.isCompleted());
    }
}
