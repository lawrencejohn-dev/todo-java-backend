package dev.lawrencejohn.todo.services;

import dev.lawrencejohn.todo.dtos.requests.CreateTodoRequest;
import dev.lawrencejohn.todo.dtos.responses.TodoResponse;
import org.springframework.stereotype.Service;

@Service
public interface TodoService {

    TodoResponse createTodo(CreateTodoRequest request);

    TodoResponse getTodoById(String id);
}
