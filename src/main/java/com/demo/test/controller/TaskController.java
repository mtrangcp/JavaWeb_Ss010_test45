package com.demo.test.controller;

import com.demo.test.model.entity.TaskItem;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class TaskController {

    private List<TaskItem> tasks = new ArrayList<>();

    public TaskController() {
        tasks.add(new TaskItem("T1", "Học Spring MVC", LocalDate.now().plusDays(3), "HIGH"));
        tasks.add(new TaskItem("T2", "Làm bài tập Java", LocalDate.now().plusDays(5), "MEDIUM"));
    }

    @GetMapping("/tasks")
    public String getTasks(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }

    @GetMapping("/tasks/add")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    @PostMapping("/tasks")
    public String saveTask( @Valid @ModelAttribute("taskItem") TaskItem taskItem,
            BindingResult result,  Model model) {

        if (result.hasErrors()) {
            return "task-form";
        }

        taskItem.setId("T" + (tasks.size() + 1));
        tasks.add(taskItem);

        return "redirect:/tasks";
    }
}
