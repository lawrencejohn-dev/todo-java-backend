package dev.lawrencejohn.todo.dtos.responses;

import dev.lawrencejohn.todo.data.models.enums.Priority;
import dev.lawrencejohn.todo.data.models.enums.TodoStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TodoResponse {

    private String id;
    private String title;
    private String description;
    private TodoStatus status;
    private Priority priority;
    private LocalDateTime dueAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime completedAt;
}
