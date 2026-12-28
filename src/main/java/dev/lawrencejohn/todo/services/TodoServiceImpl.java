package dev.lawrencejohn.todo.services;

import dev.lawrencejohn.todo.data.models.Todo;
import dev.lawrencejohn.todo.data.models.enums.Priority;
import dev.lawrencejohn.todo.data.repositories.TodoRepository;
import dev.lawrencejohn.todo.dtos.requests.CreateTodoRequest;
import dev.lawrencejohn.todo.dtos.responses.TodoResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TodoServiceImpl implements TodoService {

    @Autowired
    private TodoRepository todoRepository;

    @Override
    public TodoResponse createTodo(CreateTodoRequest request) {
        LocalDateTime now = LocalDateTime.now();

        Todo todo = new Todo();
        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setPriority(request.getPriority() == null ? Priority.MEDIUM : request.getPriority());
        todo.setDueAt(request.getDueAt());
        todo.setCreatedAt(now);
        todo.setUpdatedAt(now);

        Todo savedTodo = todoRepository.save(todo);

        TodoResponse response = new TodoResponse();
        response.setId(savedTodo.getId());
        response.setTitle(savedTodo.getTitle());
        response.setDescription(savedTodo.getDescription());
        response.setStatus(savedTodo.getStatus());
        response.setPriority(savedTodo.getPriority());
        response.setDueAt(savedTodo.getDueAt());
        response.setCreatedAt(savedTodo.getCreatedAt());
        response.setUpdatedAt(savedTodo.getUpdatedAt());
        return response;
    }
}
