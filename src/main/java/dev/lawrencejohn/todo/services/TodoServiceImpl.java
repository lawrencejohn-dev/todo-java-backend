package dev.lawrencejohn.todo.services;

import dev.lawrencejohn.todo.data.models.Todo;
import dev.lawrencejohn.todo.data.repositories.TodoRepository;
import dev.lawrencejohn.todo.dtos.requests.CreateTodoRequest;
import dev.lawrencejohn.todo.dtos.responses.TodoResponse;
import dev.lawrencejohn.todo.exceptions.TodoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static dev.lawrencejohn.todo.utils.TodoMapper.map;

@Service
public class TodoServiceImpl implements TodoService {

    @Autowired
    private TodoRepository todoRepository;

    @Override
    public TodoResponse createTodo(CreateTodoRequest request) {
        if(request.getTitle() == null || request.getTitle().isBlank()) {
            throw new TodoException("Todo title cannot be empty");
        }

        Todo newTodo = map(request);
        Todo savedTodo = todoRepository.save(newTodo);
        return map(savedTodo);
    }
}
