package com.example.todo_list.todo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TodoCreateRequest(
        @NotBlank @Size(max = 80) String title,
        @NotBlank @Size(max = 1000) String content
) {}
