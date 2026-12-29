package dev.lawrencejohn.todo.dtos.requests;

import dev.lawrencejohn.todo.data.models.enums.Priority;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateTodoRequest {

    private String title;
    private String description;
    private Priority priority;
    private LocalDateTime dueAt;
}
