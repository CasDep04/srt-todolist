package com.example.todolist.repository;

import com.example.todolist.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface TodoRepository extends JpaRepository<Todo, Long> {

    @Modifying
    @Query("UPDATE Todo t SET t.progress = :progress, t.dateComplete = :dateComplete WHERE t.id = :id")
    void updateProgress(@Param("id") Long id, @Param("progress") boolean progress, @Param("dateComplete") LocalDate dateComplete);
}
