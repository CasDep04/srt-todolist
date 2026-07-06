package com.example.todolist.controller;

import com.example.todolist.dto.CreateTodoRequest;
import com.example.todolist.dto.MessageResponse;
import com.example.todolist.dto.TodoResponse;
import com.example.todolist.model.Todo;
import com.example.todolist.service.TodoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public List<TodoResponse> getAll() {
        return todoService.findAll().stream().map(TodoResponse::from).toList();
    }

    @GetMapping("/{id}")
    public TodoResponse getById(@PathVariable Long id) {
        return TodoResponse.from(todoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<MessageResponse> create(@RequestBody CreateTodoRequest request) {
        todoService.create(request);
        return ResponseEntity.status(201).body(new MessageResponse("Todo created"));
    }

    @PutMapping("/{id}")
    public MessageResponse update(@PathVariable Long id, @RequestBody Todo todo) {
        todoService.update(id, todo);
        return new MessageResponse("Todo updated");
    }

    @PatchMapping("/{id}/complete")
    public MessageResponse complete(@PathVariable Long id) {
        todoService.complete(id);
        return new MessageResponse("Todo completion status updated");
    }

    @DeleteMapping("/{id}")
    public MessageResponse delete(@PathVariable Long id) {
        todoService.delete(id);
        return new MessageResponse("Todo deleted");
    }
}