package dev.lawrencejohn.todo.services;

import dev.lawrencejohn.todo.data.models.enums.Priority;
import dev.lawrencejohn.todo.data.models.enums.TodoStatus;
import dev.lawrencejohn.todo.dtos.requests.CreateTodoRequest;
import dev.lawrencejohn.todo.dtos.requests.UpdateTodoRequest;
import dev.lawrencejohn.todo.dtos.responses.TodoResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TodoService {

    TodoResponse createTodo(CreateTodoRequest request);
    TodoResponse getTodoById(String id);
    List<TodoResponse> getAllTodos();
    TodoResponse updateTodo(String id, UpdateTodoRequest updateRequest);
    TodoResponse updateTodoStatus(String id, TodoStatus todoStatus);
    void deleteTodo(String id);
    List<TodoResponse> searchTodos(String title);
    List<TodoResponse> filterTodosByStatus(TodoStatus status);
    List<TodoResponse> filterTodosByPriority(Priority priority);
}
