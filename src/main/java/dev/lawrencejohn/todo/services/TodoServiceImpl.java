package dev.lawrencejohn.todo.services;

import dev.lawrencejohn.todo.data.models.Todo;
import dev.lawrencejohn.todo.data.models.enums.Priority;
import dev.lawrencejohn.todo.data.repositories.TodoRepository;
import dev.lawrencejohn.todo.dtos.requests.CreateTodoRequest;
import dev.lawrencejohn.todo.dtos.responses.TodoResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static dev.lawrencejohn.todo.utils.TodoMapper.map;

@Service
public class TodoServiceImpl implements TodoService {

    @Autowired
    private TodoRepository todoRepository;

    @Override
    public TodoResponse createTodo(CreateTodoRequest request) {
        Todo newTodo = map(request);
        Todo savedTodo = todoRepository.save(newTodo);
        return map(savedTodo);
    }
}
