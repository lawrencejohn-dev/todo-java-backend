package dev.lawrencejohn.todo.data.repositories;

import dev.lawrencejohn.todo.data.models.Todo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TodoRepository extends MongoRepository<Todo, String> {
}
