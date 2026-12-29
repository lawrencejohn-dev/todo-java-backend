package dev.lawrencejohn.todo.validator;

import dev.lawrencejohn.todo.dtos.requests.CreateTodoRequest;
import dev.lawrencejohn.todo.exceptions.TodoException;

public class TodoRequestValidator {

    public static void validator(CreateTodoRequest request) {
        if(request.getTitle() == null || request.getTitle().isBlank()) {
            throw new TodoException("Todo title cannot be empty");
        }
        if(request.getDescription() == null || request.getDescription().isBlank()) {
            throw new TodoException("Todo description cannot be empty");
        }
    }
}
