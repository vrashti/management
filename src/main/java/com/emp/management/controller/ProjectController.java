package com.emp.management.controller;

import com.emp.management.dto.ProjectDTO;

import com.emp.management.dto.ResponseEnvelope;
import com.emp.management.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService service;

    @PostMapping
    public ResponseEnvelope<ProjectDTO> createProject(@RequestBody ProjectDTO dto) {
        return service.createProject(dto);
    }

    @GetMapping
    public ResponseEnvelope<List<ProjectDTO>> getAllProjects() {
        return service.getAllProjects();
    }

    @DeleteMapping("/{id}")
    public ResponseEnvelope<String> deleteProject(@PathVariable Long id) {
        return service.deleteProject(id);
    }
}