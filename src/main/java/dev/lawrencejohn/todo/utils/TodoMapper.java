package dev.lawrencejohn.todo.utils;

import dev.lawrencejohn.todo.data.models.Todo;
import dev.lawrencejohn.todo.data.models.enums.Priority;
import dev.lawrencejohn.todo.dtos.requests.CreateTodoRequest;
import dev.lawrencejohn.todo.dtos.responses.TodoResponse;

import java.time.LocalDateTime;

public class TodoMapper {

    public static Todo map(CreateTodoRequest request) {
        LocalDateTime now = LocalDateTime.now();

        Todo newTodo = new Todo();
        newTodo.setTitle(request.getTitle());
        newTodo.setDescription(request.getDescription());
        newTodo.setPriority(request.getPriority() == null ? Priority.MEDIUM : request.getPriority());
        newTodo.setDueAt(request.getDueAt());
        newTodo.setCreatedAt(now);
        newTodo.setUpdatedAt(now);
        return newTodo;
    }

    public static TodoResponse map(Todo savedTodo) {
        TodoResponse response = new TodoResponse();
        response.setId(savedTodo.getId());
        response.setTitle(savedTodo.getTitle());
        response.setDescription(savedTodo.getDescription());
        response.setStatus(savedTodo.getStatus());
        response.setPriority(savedTodo.getPriority());
        response.setDueAt(savedTodo.getDueAt());
        response.setCreatedAt(savedTodo.getCreatedAt());
        response.setUpdatedAt(savedTodo.getUpdatedAt());
        response.setCompletedAt(savedTodo.getCompletedAt());
        return response;
    }
}
