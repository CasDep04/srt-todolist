package com.example.todolist.dto;

import com.example.todolist.model.Priority;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateTodoRequest(
        String name,
        @NotNull(message = "Priority is mandatory") Priority priority,
        LocalDate dateComplete) {
}
