package com.example.todolist.dto;

import com.example.todolist.model.Priority;
import com.example.todolist.model.Todo;

import java.time.LocalDate;

public record TodoResponse(Long id, String name, boolean progress, Priority priority, LocalDate createdAt, LocalDate dateComplete) {

    public static TodoResponse from(Todo todo) {
        return new TodoResponse(todo.getId(), todo.getName(), todo.isProgress(), todo.getPriority(), todo.getCreatedAt(), todo.getDateComplete());
    }
}
