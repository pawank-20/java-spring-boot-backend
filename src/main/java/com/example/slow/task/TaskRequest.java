package com.example.slow.task;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Information required to create or update a task")
public record TaskRequest(
        @Schema(description = "Task title", example = "Review compliance report")
        @NotBlank(message = "Title is required") String title,

        @Schema(description = "Task priority", example = "High")
        @NotBlank(message = "Priority is required") String priority) {
}
