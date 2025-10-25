package com.skillhive.service;

import com.skillhive.model.Project;
import com.skillhive.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    @Autowired
    private ProjectRepository repo;

    public Project create(Project p){ return repo.save(p); }
    public List<Project> listAll(){ return repo.findAll(); }
}
