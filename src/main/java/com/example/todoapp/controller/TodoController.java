package com.example.todoapp.controller;

import com.example.todoapp.dto.TodoRequestDto;
import com.example.todoapp.dto.TodoResponseDto;
import com.example.todoapp.dto.TodoStatsResponseDto;
import com.example.todoapp.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController bedeutet:
// Diese Klasse ist ein REST Controller.
//
// Spring erkennt dadurch:
// -> Diese Klasse verarbeitet HTTP Requests.
//
// Außerdem:
// Rückgabewerte werden automatisch als JSON zurückgegeben.
@RestController
// Definiert die Basis-URL für alle Methoden in diesem Controller.
//
// Alle Endpoints beginnen dadurch mit:
//
// http://localhost:8080/api/todos
@RequestMapping("/api/todos")
public class TodoController {

    // Referenz auf den Service.
    //
    // final bedeutet:
    // Die Variable kann nach der Initialisierung
    // nicht mehr verändert werden.
    //
    // Der Controller nutzt den Service,
    // um CRUD Operationen auszuführen.
    private final TodoService todoService;

    // Konstruktor Injection.
    //
    // Spring erstellt automatisch ein TodoService Objekt
    // und übergibt es hier hinein.
    //
    // Vorteil:
    // - sauber
    // - testbar
    // - empfohlene Spring Methode
    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // @PostMapping verarbeitet HTTP POST Requests.
    //
    // URL:
    // POST http://localhost:8080/api/todos/create
    //
    // Wird verwendet um neue Daten anzulegen.
    @PostMapping("/create")
    // @RequestBody bedeutet:
    // Der JSON Body aus dem Request wird automatisch
    // in ein TodoRequestDto Objekt umgewandelt.
    //
    // Beispiel JSON:
    // {
    //   "title": "Java lernen",
    //   "completed": false
    // }
    //
    // Rückgabe:
    // TodoResponseDto wird automatisch als JSON zurückgegeben.
    public TodoResponseDto createTodo(@RequestBody TodoRequestDto requestDto) {
        // Übergibt die Daten an den Service.
        //
        // Der Service:
        // -> erstellt die Entity
        // -> speichert sie in der Datenbank
        // -> erstellt ein Response DTO
        return todoService.createTodo(requestDto);
    }

    // @GetMapping verarbeitet HTTP GET Requests.
    //
    // URL:
    // GET http://localhost:8080/api/todos/all
    //
    // Wird verwendet um Daten zu lesen.
    @GetMapping("/all")
    // Gibt eine Liste aller Todos zurück.
    public List<TodoResponseDto> getAllTodos() {
        return todoService.getAllTodos();
    }

    // {id} ist eine Path Variable.
    //
    // Beispiel:
    // GET /api/todos/1
    //
    // Dann ist:
    // id = 1
    @GetMapping("/{id}")
    // @PathVariable liest den Wert aus der URL aus.
    //
    // Beispiel:
    // /api/todos/5
    //
    // -> id = 5
    public TodoResponseDto getTodoById(@PathVariable Long id) {
        // Holt ein einzelnes Todo anhand der ID.
        return todoService.getTodoById(id);
    }

    // @PutMapping verarbeitet HTTP PUT Requests.
    //
    // PUT wird verwendet um Daten zu aktualisieren.
    //
    // URL:
    // PUT /api/todos/1
    @PutMapping("/{id}")
    // Kombination aus:
    // - @PathVariable -> ID aus URL
    // - @RequestBody -> neue Daten aus JSON
    public TodoResponseDto updateTodo(@PathVariable Long id, @RequestBody TodoRequestDto requestDto) {
        // Übergibt ID + neue Daten an den Service.
        return todoService.updateTodo(id, requestDto);
    }

    // @DeleteMapping verarbeitet HTTP DELETE Requests.
    //
    // URL:
    // DELETE /api/todos/1
    //
    // Wird verwendet um Daten zu löschen.
    @DeleteMapping("/{id}")
    // Löscht ein Todo anhand der ID.
    public void deleteTodo(@PathVariable Long id) {
        // Service löscht das Todo aus der Datenbank.
        todoService.deleteTodo(id);
    }

    // Zusätzlicher Endpoint:
    //
    // Gibt nur offene Todos zurück.
    //
    // URL:
    // GET /api/todos/open
    @GetMapping("/open")
    public List<TodoResponseDto> getOpenTodos() {
        // Holt nur Todos mit:
        // completed = false
        return todoService.getOpenTodos();
    }

    // Zusätzlicher Filter Endpoint.
    //
    // URL Beispiele:
    //
    // GET /api/todos/status?completed=true
    //
    // GET /api/todos/status?completed=false
    //
    // ?completed=... ist ein Query Parameter.
    @GetMapping("/status")
    // @RequestParam liest Query Parameter aus der URL.
    //
    // Beispiel:
    // ?completed=true
    //
    // -> completed = true
    public List<TodoResponseDto> getTodosByStatus(@RequestParam boolean completed) {
        // Holt Todos anhand des Status.
        return todoService.getTodosByStatus(completed);
    }

    @GetMapping("/stats")
    public TodoStatsResponseDto getTodoStats() {
        return todoService.getTodoStats();
    }
}