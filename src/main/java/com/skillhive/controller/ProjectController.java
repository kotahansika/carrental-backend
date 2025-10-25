package com.skillhive.controller;

import com.skillhive.model.Project;
import com.skillhive.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    @Autowired
    private ProjectService service;

    @PostMapping
    public Project create(@RequestBody Project p){ return service.create(p); }

    @GetMapping
    public List<Project> list(){ return service.listAll(); }
}
