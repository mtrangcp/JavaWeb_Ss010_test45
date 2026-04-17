package com.demo.test.model.entity;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class TaskItem {
    private String id;
    @NotBlank(message = "Title không được để trống !")
    @Size(min = 5, message = "Tên công việc phải có ít nhất 5 ký tự!")
    private String title;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Deadline không được để trống!")
    @Future(message = "Deadline phải là ngày trong tương lai!")
    private LocalDate deadline;

    @NotBlank(message = "Priority không được để trống!")
    @Pattern(regexp = "HIGH|MEDIUM|LOW", message = "Priority phải là HIGH, MEDIUM hoặc LOW!")
    private String priority;

    public TaskItem() {
    }

    public TaskItem(String id, String title, LocalDate deadline, String priority) {
        this.id = id;
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
