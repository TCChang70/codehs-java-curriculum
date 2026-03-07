package com.todoapp.controller;

import com.todoapp.model.InMemoryTodoDAO;
import com.todoapp.model.TodoDAO;
import com.todoapp.model.TodoItem;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Controller servlet for the Todo application.
 * Handles all CRUD operations via the "action" request parameter.
 *
 * URL pattern: /todos
 */
@WebServlet("/todos")
public class TodoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private TodoDAO dao;

    @Override
    public void init() {
        dao = new InMemoryTodoDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "add":
                showAddForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            default:
                listTodos(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null) {
            action = "";
        }

        switch (action) {
            case "add":
                addTodo(request, response);
                break;
            case "edit":
                updateTodo(request, response);
                break;
            case "delete":
                deleteTodo(request, response);
                break;
            case "toggle":
                toggleTodo(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/todos");
                break;
        }
    }

    private void listTodos(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<TodoItem> todos = dao.findAll();
        request.setAttribute("todos", todos);
        request.getRequestDispatcher("/views/list.jsp").forward(request, response);
    }

    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/views/add.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = parseId(request.getParameter("id"));
        if (id < 0) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid id");
            return;
        }
        TodoItem item = dao.findById(id);
        if (item == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Todo item not found");
            return;
        }
        request.setAttribute("todo", item);
        request.getRequestDispatcher("/views/edit.jsp").forward(request, response);
    }

    private void addTodo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String title = request.getParameter("title");
        String description = request.getParameter("description");

        if (title == null || title.trim().isEmpty()) {
            request.setAttribute("error", "標題不得為空");
            request.getRequestDispatcher("/views/add.jsp").forward(request, response);
            return;
        }

        TodoItem item = new TodoItem();
        item.setTitle(title.trim());
        item.setDescription(description != null ? description.trim() : "");
        dao.add(item);

        response.sendRedirect(request.getContextPath() + "/todos");
    }

    private void updateTodo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = parseId(request.getParameter("id"));
        if (id < 0) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid id");
            return;
        }

        TodoItem item = dao.findById(id);
        if (item == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Todo item not found");
            return;
        }

        String title = request.getParameter("title");
        String description = request.getParameter("description");
        boolean completed = "on".equals(request.getParameter("completed"));

        if (title == null || title.trim().isEmpty()) {
            request.setAttribute("todo", item);
            request.setAttribute("error", "標題不得為空");
            request.getRequestDispatcher("/views/edit.jsp").forward(request, response);
            return;
        }

        item.setTitle(title.trim());
        item.setDescription(description != null ? description.trim() : "");
        item.setCompleted(completed);
        dao.update(item);

        response.sendRedirect(request.getContextPath() + "/todos");
    }

    private void deleteTodo(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = parseId(request.getParameter("id"));
        if (id >= 0) {
            dao.delete(id);
        }
        response.sendRedirect(request.getContextPath() + "/todos");
    }

    private void toggleTodo(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = parseId(request.getParameter("id"));
        if (id >= 0) {
            TodoItem item = dao.findById(id);
            if (item != null) {
                item.setCompleted(!item.isCompleted());
                dao.update(item);
            }
        }
        response.sendRedirect(request.getContextPath() + "/todos");
    }

    /** Parses an integer from a string, returning -1 on failure. */
    private int parseId(String value) {
        if (value == null) {
            return -1;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
