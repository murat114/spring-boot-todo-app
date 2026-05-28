package com.example.todoapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// Dieses DTO wird verwendet,
// um Daten vom Server ZURÜCK an den Client zu senden.
// Warum eigenes Response DTO?
//
// -> bessere Kontrolle über die API
// -> nur gewünschte Daten zurückgeben
// -> saubere Trennung zwischen Entity und API
@Data
@AllArgsConstructor
public class TodoResponseDto {

    private Long id;
    private String title;
    private boolean completed;
}