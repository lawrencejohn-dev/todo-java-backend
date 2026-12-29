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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TodoServiceImplTest {

    @Autowired
    private TodoRepository todoRepository;

    @Autowired
    private TodoService todoService;

    @BeforeEach
    public void setUp() {
        todoRepository.deleteAll();
    }

    @Test
    public void testThatCreateTodoSavesTodoWithDefaultValues() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Todo");
        request.setDescription("Create my first todo");
        request.setPriority(Priority.HIGH);

        TodoResponse savedTodo = todoService.createTodo(request);

        assertEquals(1, todoRepository.count());
        assertEquals("Todo", savedTodo.getTitle());
        assertEquals("Create my first todo", savedTodo.getDescription());
        assertEquals(TodoStatus.PENDING, savedTodo.getStatus());
        assertEquals(Priority.HIGH, savedTodo.getPriority());
    }

    @Test
    public void testThatCreateTodoSDefaultsToMediumPriority() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Todo");
        request.setDescription("Create my first todo");

        TodoResponse savedTodo = todoService.createTodo(request);

        assertEquals(1, todoRepository.count());
        assertEquals("Todo", savedTodo.getTitle());
        assertEquals("Create my first todo", savedTodo.getDescription());
        assertEquals(TodoStatus.PENDING, savedTodo.getStatus());
        assertEquals(Priority.MEDIUM, savedTodo.getPriority());
    }

    @Test
    public void testCreateTodoSavesTodoInMongoDB() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Read a book");
        request.setDescription("Read 20 pages");

        TodoResponse response = todoService.createTodo(request);

        assertNotNull(response.getId());

        Todo savedTodo = todoRepository.findById(response.getId()).get();

        assertEquals("Read a book", savedTodo.getTitle());
        assertEquals("Read 20 pages", savedTodo.getDescription());
        assertEquals(TodoStatus.PENDING, savedTodo.getStatus());
    }

    @Test
    public void testThatCreateTodoSetsTheTime() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Todo");
        request.setDescription("Create my first todo");

        TodoResponse savedTodo = todoService.createTodo(request);

        assertEquals(1, todoRepository.count());
        assertNotNull(savedTodo.getCreatedAt());
        assertNotNull(savedTodo.getUpdatedAt());
        assertNull(savedTodo.getCompletedAt());
    }

    @Test
    public void testThatCreateTodoRejectsEmptyTitle() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle(" ");
        assertThrows(TodoException.class, ()-> todoService.createTodo(request));
        assertEquals(0, todoRepository.count());
    }

    @Test
    public void testThatCreateTodoRejectsNullTitle() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle(null);
        assertThrows(TodoException.class, ()-> todoService.createTodo(request));
        assertEquals(0, todoRepository.count());
    }

    @Test
    public void testThatCreateTodoRejectsEmptyDescription() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Todo");
        request.setDescription(" ");
        assertThrows(TodoException.class, ()-> todoService.createTodo(request));
        assertEquals(0, todoRepository.count());
    }

    @Test
    public void testThatCreateTodoRejectsNullDescription() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Todo");
        request.setDescription(null);
        assertThrows(TodoException.class, ()-> todoService.createTodo(request));
        assertEquals(0, todoRepository.count());
    }

    @Test
    public void testThatGetTodoByIdReturnsCorrectTodo() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Todo");
        request.setDescription("Create my first todo");
        request.setPriority(Priority.HIGH);

        TodoResponse savedTodo = todoService.createTodo(request);

        TodoResponse foundTodo = todoService.getTodoById(savedTodo.getId());

        assertNotNull(foundTodo);
        assertEquals(savedTodo.getId(), foundTodo.getId());
        assertEquals("Todo", foundTodo.getTitle());
        assertEquals("Create my first todo", foundTodo.getDescription());
        assertEquals(Priority.HIGH, foundTodo.getPriority());
    }

    @Test
    public void testThatGetTodoByIdThrowsExceptionWhenIdDoesNotExist() {
        assertThrows(TodoNotFoundException.class, ()-> todoService.getTodoById("wrong-id"));
    }

    @Test
    public void testThatGetAllTodosReturnsAllTodos() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest firstRequest = new CreateTodoRequest();
        firstRequest.setTitle("Todo");
        firstRequest.setDescription("Create my first todo");
        firstRequest.setPriority(Priority.HIGH);

        CreateTodoRequest secondRequest = new CreateTodoRequest();
        secondRequest.setTitle("Todo");
        secondRequest.setDescription("Create my second todo");
        secondRequest.setPriority(Priority.HIGH);

        todoService.createTodo(firstRequest);
        todoService.createTodo(secondRequest);

        List<TodoResponse> todos = todoService.getAllTodos();

        assertEquals(2, todos.size());
    }

    @Test
    public void testThatGetAllTodosReturnsEmptyListWhenItIsEmpty() {
        List<TodoResponse> todos = todoService.getAllTodos();

        assertNotNull(todos);
        assertTrue(todos.isEmpty());
    }

    @Test
    public void testThatUpdateTodoUpdatesExistingTodo() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest createRequest = new CreateTodoRequest();
        createRequest.setTitle("Todo");
        createRequest.setDescription("Create my first todo");
        createRequest.setPriority(Priority.LOW);

        TodoResponse savedTodo = todoService.createTodo(createRequest);

        UpdateTodoRequest updateRequest = new UpdateTodoRequest();
        updateRequest.setTitle("Update my todo");
        updateRequest.setDescription("Update my description");
        updateRequest.setPriority(Priority.HIGH);

        TodoResponse updatedTodo = todoService.updateTodo(savedTodo.getId(), updateRequest);

        assertEquals("Update my todo", updatedTodo.getTitle());
        assertEquals("Update my description", updatedTodo.getDescription());
        assertEquals(Priority.HIGH, updatedTodo.getPriority());
        assertEquals(savedTodo.getId(), updatedTodo.getId());

    }

    @Test
    public void testThatUpdateTodoThrowsExceptionWhenIdDoesNotExist() {
        UpdateTodoRequest request = new UpdateTodoRequest();
        request.setTitle("Updated todo title");
        request.setDescription("Updated todo description");
        assertThrows(TodoNotFoundException.class, () -> todoService.updateTodo("nonexistent-id", request));
    }

    @Test
    public void testThatUpdateTodoStatusChangesTheStatus() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Todo");
        request.setDescription("Create my first todo");
        request.setPriority(Priority.HIGH);

        TodoResponse savedTodo = todoService.createTodo(request);

        TodoResponse updatedTodo = todoService.updateTodoStatus(savedTodo.getId(), TodoStatus.COMPLETED);

        assertEquals(updatedTodo.getId(), savedTodo.getId());
        assertEquals(TodoStatus.COMPLETED, updatedTodo.getStatus());
        assertNotNull(updatedTodo.getCompletedAt());
    }

    @Test
    public void testThatUpdateTodoStatusThrowsExceptionWhenIdDoesNotExist() {
        assertThrows(TodoNotFoundException.class, () -> todoService.updateTodoStatus("nonexistent-id", TodoStatus.COMPLETED));
    }

    @Test
    public void testThatCompletedTodoCanBeReopened() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Todo");
        request.setDescription("Create my first todo");
        request.setPriority(Priority.HIGH);

        TodoResponse savedTodo = todoService.createTodo(request);
        todoService.updateTodoStatus(savedTodo.getId(), TodoStatus.COMPLETED);
        TodoResponse reopenedTodo = todoService.updateTodoStatus(savedTodo.getId(), TodoStatus.PENDING);

        assertNull(reopenedTodo.getCompletedAt());
        assertEquals(TodoStatus.PENDING, reopenedTodo.getStatus());

    }

    @Test
    public void testThatDeleteTodoRemovesTodo() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest request = new CreateTodoRequest();
        request.setTitle("Todo");
        request.setDescription("Create my first todo");
        request.setPriority(Priority.HIGH);

        TodoResponse savedTodo = todoService.createTodo(request);

        assertTrue(todoRepository.existsById(savedTodo.getId()));

        todoService.deleteTodo(savedTodo.getId());

        assertFalse(todoRepository.existsById(savedTodo.getId()));
    }

    @Test
    public void testThatDeleteTodoThrowsExceptionWhenIdDoesNotExist() {
        assertThrows(TodoNotFoundException.class, () -> todoService.deleteTodo("nonexistent-id"));
    }

    @Test
    public void testThatSearchTodosReturnsMatchingTodos() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest firstRequest = new CreateTodoRequest();
        firstRequest.setTitle("Learn Spring Boot");
        firstRequest.setDescription("Create todo using Spring Boot");

        CreateTodoRequest secondRequest = new CreateTodoRequest();
        secondRequest.setTitle("Avengers Doomsday");
        secondRequest.setDescription("Watch the full movie");

        todoService.createTodo(firstRequest);
        todoService.createTodo(secondRequest);

        List<TodoResponse> results = todoService.searchTodos("Spring");

        assertEquals(1, results.size());
        assertEquals("Learn Spring Boot", results.get(0).getTitle());
        assertEquals("Create todo using Spring Boot", results.get(0).getDescription());
    }

    @Test
    public void testThatSearchTodosReturnsEmptyListWhenNoMatch() {
        List<TodoResponse> results = todoService.searchTodos("Cooking");

        assertTrue(results.isEmpty());
    }

    @Test
    public void testThatFilterTodosByStatusReturnsMatchingTodos() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest firstRequest = new CreateTodoRequest();
        firstRequest.setTitle("Learn Spring Boot");
        firstRequest.setDescription("Create todo using Spring Boot");

        CreateTodoRequest secondRequest = new CreateTodoRequest();
        secondRequest.setTitle("Avengers Doomsday");
        secondRequest.setDescription("Watch the full movie");

        todoService.createTodo(firstRequest);
        TodoResponse secondTodo = todoService.createTodo(secondRequest);

        todoService.updateTodoStatus(secondTodo.getId(), TodoStatus.COMPLETED);

        List<TodoResponse> results = todoService.filterTodosByStatus(TodoStatus.COMPLETED);

        assertEquals(1, results.size());
        assertEquals("Avengers Doomsday", results.get(0).getTitle());
        assertEquals("Watch the full movie", results.get(0).getDescription());
    }

    @Test
    public void testThatFilterTodosByStatusReturnsEmptyList() {
        List<TodoResponse> results = todoService.filterTodosByStatus(TodoStatus.COMPLETED);

        assertTrue(results.isEmpty());
    }

    @Test
    public void testThatFilterTodosByPriorityReturnsMatchingTodos() {
        assertEquals(0, todoRepository.count());

        CreateTodoRequest firstRequest = new CreateTodoRequest();
        firstRequest.setTitle("Learn Spring Boot");
        firstRequest.setDescription("Create todo using Spring Boot");
        firstRequest.setPriority(Priority.HIGH);

        CreateTodoRequest secondRequest = new CreateTodoRequest();
        secondRequest.setTitle("Avengers Doomsday");
        secondRequest.setDescription("Watch the full movie");
        secondRequest.setPriority(Priority.LOW);

        todoService.createTodo(firstRequest);
        todoService.createTodo(secondRequest);

        List<TodoResponse> results = todoService.filterTodosByPriority(Priority.HIGH);

        assertEquals(1, results.size());
        assertEquals("Learn Spring Boot", results.get(0).getTitle());
        assertEquals("Create todo using Spring Boot", results.get(0).getDescription());
        assertEquals(Priority.HIGH, results.get(0).getPriority());
    }

    @Test
    public void testThatFilterTodosByPriorityReturnsEmptyList() {
        List<TodoResponse> results = todoService.filterTodosByPriority(Priority.HIGH);
        assertTrue(results.isEmpty());
    }
}