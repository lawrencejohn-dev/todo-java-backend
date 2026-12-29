package dev.lawrencejohn.todo.data.repositories;

import dev.lawrencejohn.todo.data.models.Todo;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TodoRepository extends MongoRepository<Todo, String> {
    List<Todo> findByTitleContainingIgnoreCase(String title);
}
