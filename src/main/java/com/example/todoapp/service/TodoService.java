package com.example.todoapp.service;

import com.example.todoapp.dto.TodoRequestDto;
import com.example.todoapp.dto.TodoResponseDto;
import com.example.todoapp.dto.TodoStatsResponseDto;
import com.example.todoapp.entity.Todo;
import com.example.todoapp.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    // Erstellt ein neues Todo.
    //
    // Ablauf:
    //
    // 1. Request DTO kommt vom Controller
    // 2. Entity wird erstellt
    // 3. Daten werden gesetzt
    // 4. Entity wird gespeichert
    // 5. Response DTO wird zurückgegeben
    public TodoResponseDto createTodo(TodoRequestDto requestDto) {
        // Erstellt ein neues Todo Objekt.
        Todo todo = new Todo();
        // Übernimmt den Titel aus dem Request DTO.
        //
        // requestDto.getTitle()
        // liest den Titel aus dem JSON Request.
        todo.setTitle(requestDto.getTitle());

        // Übernimmt den completed Status.
        todo.setCompleted(requestDto.isCompleted());

        // Speichert das Todo in der Datenbank.
        //
        // save(...) kommt von JpaRepository.
        //
        // Hibernate führt intern ein INSERT SQL aus.
        //
        // Rückgabe:
        // Das gespeicherte Objekt inklusive generierter ID.
        Todo savedTodo = todoRepository.save(todo);

        // Wandelt die Entity in ein Response DTO um.
        return mapToResponseDto(savedTodo);
    }

    // Gibt alle Todos zurück.
    public List<TodoResponseDto> getAllTodos() {
        // findAll() kommt von JpaRepository.
        //
        // Holt alle Datensätze aus der Tabelle.
        //
        // Rückgabe:
        // List<Todo>
        return todoRepository.findAll()
                // stream() erzeugt einen Stream.
                //
                // Streams werden verwendet,
                // um Daten einfacher zu verarbeiten.
                .stream()
                // map(...) transformiert jedes Objekt.
                //
                // Hier:
                //
                // Todo -> TodoResponseDto
                //
                // this::mapToResponseDto ist eine Method Reference.
                //
                // Entspricht:
                //
                // todo -> mapToResponseDto(todo)
                .map(this::mapToResponseDto)
                // toList() sammelt alle Ergebnisse
                // wieder in einer Liste.
                .toList();
    }

    public TodoResponseDto getTodoById(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo nicht gefunden"));

        // Wandelt Entity in Response DTO um.
        return mapToResponseDto(todo);
    }

    public TodoResponseDto updateTodo(Long id, TodoRequestDto requestDto) {
        // Sucht zuerst das Todo in der Datenbank.
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo nicht gefunden"));

        // Überschreibt den Titel
        // mit den neuen Daten aus dem Request.
        todo.setTitle(requestDto.getTitle());
        todo.setCompleted(requestDto.isCompleted());

        // save(...) funktioniert auch für Updates.
        //
        // Hibernate erkennt:
        // Objekt besitzt bereits eine ID.
        //
        // Deshalb wird intern ein UPDATE SQL ausgeführt.
        Todo updatedTodo = todoRepository.save(todo);

        // Rückgabe als Response DTO.
        return mapToResponseDto(updatedTodo);
    }

    public void deleteTodo(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo nicht gefunden"));

        // Führt intern ein DELETE SQL aus.
        todoRepository.delete(todo);
    }

    // Gibt nur offene Todos zurück.
    //
    // Offen bedeutet:
    // completed = false
    public List<TodoResponseDto> getOpenTodos() {
        return todoRepository.findByCompleted(false)
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    // Filtert Todos nach Status.
    //
    // Beispiel:
    //
    // true  -> erledigte Todos
    // false -> offene Todos
    public List<TodoResponseDto> getTodosByStatus(boolean completed) {
        // Übergibt den Status an die Repository Methode.
        return todoRepository.findByCompleted(completed)
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    // Die Methode wandelt ein Todo-Objekt (Entity) in ein TodoResponseDto um.
    // Es wird gemacht damit nicht direkt die Entity an den Client zurückgibt.
    // Sorgt für: saubere Trennung, bessere Kontroller, Sicherheit, flexiblere API
    // Erstellt ein neues Response DTO
    // mit den Daten aus der Entity.
    private TodoResponseDto mapToResponseDto(Todo todo) {
        return new TodoResponseDto(
                todo.getId(),
                todo.getTitle(),
                todo.isCompleted()
        );
    }

    public TodoStatsResponseDto getTodoStats() {

        long totalTodos = todoRepository.count();
        long completedTodos = todoRepository.countByCompleted(true);
        long openTodos = todoRepository.countByCompleted(false);

        double completedPercentage = 0;

        if (totalTodos > 0) {
            completedPercentage = ((double) completedTodos / totalTodos) * 100;
        }

        return new TodoStatsResponseDto(
                totalTodos,
                completedTodos,
                openTodos,
                completedPercentage
        );
    }
}