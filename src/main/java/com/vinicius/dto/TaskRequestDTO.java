package com.vinicius.dto;

import jakarta.validation.constraints.NotBlank;

public class TaskRequestDTO {
    @NotBlank(message = "Title is mandatory")
    private String title;
    private String description;
    @NotBlank(message = "Status is mandatory")
    private String status;

    public TaskRequestDTO() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}