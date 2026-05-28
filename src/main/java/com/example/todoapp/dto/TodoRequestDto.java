package com.example.todoapp.dto;

import lombok.Data;

@Data
// DTO = Data Transfer Object
// Warum DTO? bessere Trennung, sicherer und flexibler
// Man möchte meistens NICHT direkt die Entity
// vom Client befüllen lassen.
public class TodoRequestDto {

    private String title;

    private boolean completed;
}