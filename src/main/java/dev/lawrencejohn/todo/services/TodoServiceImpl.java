package dev.lawrencejohn.todo.services;

import dev.lawrencejohn.todo.data.models.Todo;
import dev.lawrencejohn.todo.data.models.enums.Priority;
import dev.lawrencejohn.todo.data.models.enums.TodoStatus;
import dev.lawrencejohn.todo.data.repositories.TodoRepository;
import dev.lawrencejohn.todo.dtos.requests.CreateTodoRequest;
import dev.lawrencejohn.todo.dtos.requests.UpdateTodoRequest;
import dev.lawrencejohn.todo.dtos.responses.TodoResponse;
import dev.lawrencejohn.todo.exceptions.TodoException;
import dev.lawrencejohn.todo.exceptions.TodoNotFoundException;
import dev.lawrencejohn.todo.validator.TodoRequestValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static dev.lawrencejohn.todo.utils.TodoMapper.map;

@Service
public class TodoServiceImpl implements TodoService {

    @Autowired
    private TodoRepository todoRepository;

    @Override
    public TodoResponse createTodo(CreateTodoRequest request) {
        TodoRequestValidator.validator(request);
        Todo newTodo = map(request);
        Todo savedTodo = todoRepository.save(newTodo);
        return map(savedTodo);
    }

    @Override
    public TodoResponse getTodoById(String id) {
        Optional<Todo> optionalTodo = todoRepository.findById(id);

        if(optionalTodo.isEmpty()) {
            throw new TodoNotFoundException("Todo not found with ID: " + id);
        }

        Todo todo = optionalTodo.get();

        return map(todo);
    }

    @Override
    public List<TodoResponse> getAllTodos() {
        List<Todo> todos = todoRepository.findAll();

        List<TodoResponse> todoResponses = new ArrayList<>();

        for(Todo todo : todos) {
            TodoResponse response = map(todo);
            todoResponses.add(response);
        }
        return todoResponses;
    }

    @Override
    public TodoResponse updateTodo(String id, UpdateTodoRequest request) {
        Optional<Todo> optionalTodo = todoRepository.findById(id);

        if(optionalTodo.isEmpty()) {
            throw new TodoNotFoundException("Todo not found with ID: " + id);
        }

        Todo todo = optionalTodo.get();

        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setPriority(request.getPriority());
        todo.setDueAt(request.getDueAt());
        todo.setUpdatedAt(LocalDateTime.now());

        Todo updatedTodo = todoRepository.save(todo);

        return map(updatedTodo);
    }

    @Override
    public TodoResponse updateTodoStatus(String id, TodoStatus todoStatus) {
        if(todoStatus == null) {
            throw new TodoException("Status is required");
        }

        Optional <Todo> optionalTodo = todoRepository.findById(id);

        if(optionalTodo.isEmpty()) {
            throw new TodoNotFoundException("Todo not found with ID: " + id);
        }
        Todo todo = optionalTodo.get();

        LocalDateTime now = LocalDateTime.now();

        if(todoStatus == TodoStatus.COMPLETED) {
            if(todo.getStatus() != TodoStatus.COMPLETED) {
                todo.setCompletedAt(now);
            }
        } else {
            todo.setCompletedAt(null);
        }

        todo.setStatus(todoStatus);
        todo.setUpdatedAt(now);

        return map(todoRepository.save(todo));
    }

    @Override
    public void deleteTodo(String id) {
        Optional<Todo> optionalTodo = todoRepository.findById(id);

        if(optionalTodo.isEmpty()) {
            throw new TodoNotFoundException("Todo not found with ID: " + id);
        }

        Todo todo = optionalTodo.get();

        todoRepository.delete(todo);
    }

    @Override
    public List<TodoResponse> searchTodos(String title) {
        if(title == null || title.isBlank()) {
            throw new TodoException("Search title is required");
        }

        String searchTitle = title.trim();

        List<Todo> todos = todoRepository.findByTitleContainingIgnoreCase(searchTitle);

        List<TodoResponse> todoResponses = new ArrayList<>();

        for (Todo todo : todos) {
            TodoResponse response = map(todo);
            todoResponses.add(response);
        }

        return todoResponses;
    }

    @Override
    public List<TodoResponse> filterTodosByStatus(TodoStatus status) {
        if(status == null) {
            throw new TodoException("Status is required");
        }

        List<Todo> todos = todoRepository.findByStatus(status);

        List<TodoResponse> todoResponses = new ArrayList<>();

        for (Todo todo : todos) {
            TodoResponse response = map(todo);
            todoResponses.add(response);
        }

        return todoResponses;
    }

    @Override
    public List<TodoResponse> filterTodosByPriority(Priority priority) {
        if(priority == null) {
            throw new TodoException("Priority is required");
        }

        List<Todo> todos = todoRepository.findByPriority(priority);

        List<TodoResponse> todoResponses = new ArrayList<>();

        for (Todo todo : todos) {
            TodoResponse response = map(todo);
            todoResponses.add(response);
        }

        return todoResponses;
    }
}
