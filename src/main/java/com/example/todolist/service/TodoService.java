package com.example.todolist.service;

import com.example.todolist.dto.CreateTodoRequest;
import com.example.todolist.model.Todo;
import com.example.todolist.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> findAll() {
        return todoRepository.findAll();
    }

    public Todo findById(Long id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Todo not found: " + id));
    }

    public Todo create(CreateTodoRequest request) {
        Todo todo = new Todo();
        todo.setName(request.name());
        todo.setPriority(request.priority());
        todo.setProgress(false);
        todo.setCreatedAt(LocalDate.now());
        todo.setDateComplete(request.dateComplete());
        return todoRepository.save(todo);
    }

    public Todo update(Long id, Todo update) {
        Todo existing = findById(id);
        existing.setName(update.getName());
        existing.setPriority(update.getPriority());
        existing.setProgress(update.isProgress());
        existing.setDateComplete(update.isProgress() ? LocalDate.now() : null);
        return todoRepository.save(existing);
    }

    @Transactional
    public void complete(Long id) {
        Todo existing = findById(id);
        boolean newProgress = existing.isProgress();
        LocalDate newDateComplete = newProgress ? LocalDate.now() : null;
        if(newProgress){
            newProgress = false;
        } else {
            newProgress = true;
            newDateComplete = LocalDate.now();
        }
        
        todoRepository.updateProgress(id, newProgress, newDateComplete);
    }

    public void delete(Long id) {
        if (!todoRepository.existsById(id)) {
            throw new IllegalArgumentException("Todo not found: " + id);
        }
        todoRepository.deleteById(id);
    }
}
