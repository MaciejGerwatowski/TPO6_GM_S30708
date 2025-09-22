package com.example.tpo6.controller;


import com.example.tpo6.model.Task;
import com.example.tpo6.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/data")
@CrossOrigin
public class TaskController {

    @Autowired
    private TaskRepository taskRepo;

    @GetMapping
    public List<Task> getAll() {
        return taskRepo.findAll();
    }

    @GetMapping("/sorted")
    public List<Task> getSorted() {
        return taskRepo.findAllByOrderByDescriptionAsc();
    }

    @PostMapping
    public Task create(@RequestBody Task task) {
        return taskRepo.save(task);
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task task) {
        Task existing = taskRepo.findById(id).orElseThrow();
        existing.setDescription(task.getDescription());
        existing.setDone(task.isDone());
        return taskRepo.save(existing);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        taskRepo.deleteById(id);
    }
}

