package dev.lawrencejohn.todo.controllers;

import dev.lawrencejohn.todo.data.models.enums.Priority;
import dev.lawrencejohn.todo.data.models.enums.TodoStatus;
import dev.lawrencejohn.todo.dtos.requests.CreateTodoRequest;
import dev.lawrencejohn.todo.dtos.requests.UpdateTodoRequest;
import dev.lawrencejohn.todo.dtos.responses.ApiResponse;
import dev.lawrencejohn.todo.services.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/todos")
public class TodoController {

    @Autowired
    private TodoService todoService;

    @PostMapping
    public ResponseEntity<?> createTodo(@RequestBody CreateTodoRequest request) {
        try {
            return new ResponseEntity<>(new ApiResponse(true, todoService.createTodo(request)), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTodoById(@PathVariable String id) {
        try {
            return new ResponseEntity<>(new ApiResponse(true, todoService.getTodoById(id)), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllTodos() {
        try {
            return new ResponseEntity<>(new ApiResponse(true, todoService.getAllTodos()), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTodo(@PathVariable String id, @RequestBody UpdateTodoRequest request) {
        try {
            return new ResponseEntity<>(new ApiResponse(true, todoService.updateTodo(id, request)), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateTodoStatus(@PathVariable String id, @RequestParam TodoStatus status) {
        try {
            return new ResponseEntity<>(new ApiResponse(true, todoService.updateTodoStatus(id, status)), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTodo(@PathVariable String id) {
        try {
            todoService.deleteTodo(id);
            return new ResponseEntity<>(new ApiResponse(true, "Todo deleted successfully"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchTodos(@RequestParam String title) {
        try {
            return new ResponseEntity<>(new ApiResponse(true, todoService.searchTodos(title)), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/filter/status")
    public ResponseEntity<?> filterTodosByStatus(@RequestParam TodoStatus status) {
        try {
            return new ResponseEntity<>(new ApiResponse(true, todoService.filterTodosByStatus(status)), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/filter/priority")
    public ResponseEntity<?> filterTodosByPriority(@RequestParam Priority priority) {
        try {
            return new ResponseEntity<>(new ApiResponse(true, todoService.filterTodosByPriority(priority)), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
