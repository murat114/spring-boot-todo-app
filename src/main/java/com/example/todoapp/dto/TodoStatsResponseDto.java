package com.example.todoapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TodoStatsResponseDto {

    private long totalTodos;
    private long completedTodos;
    private long openTodos;
    private double completedPercentage;
}