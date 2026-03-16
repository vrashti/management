package com.emp.management.service.impl;

import com.emp.management.dto.ProjectDTO;
import com.emp.management.dto.ResponseEnvelope;
import com.emp.management.entity.Project;
import com.emp.management.repository.ProjectRepository;

import com.emp.management.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository repository;

    @Override
    public ResponseEnvelope<ProjectDTO> createProject(ProjectDTO dto) {

        Project project = new Project();
        project.setProjectName(dto.getProjectName());

        Project saved = repository.save(project);

        ProjectDTO response = ProjectDTO.builder()
                .id(saved.getId())
                .projectName(saved.getProjectName())
                .build();

        return ResponseEnvelope.<ProjectDTO>builder()
                .data(response)
                .message("Project created successfully")
                .status(200)
                .build();
    }

    @Override
    public ResponseEnvelope<List<ProjectDTO>> getAllProjects() {

        List<ProjectDTO> list = repository.findAll()
                .stream()
                .map(p -> ProjectDTO.builder()
                        .id(p.getId())
                        .projectName(p.getProjectName())
                        .build())
                .collect(Collectors.toList());

        return ResponseEnvelope.<List<ProjectDTO>>builder()
                .data(list)
                .message("Projects fetched")
                .status(200)
                .build();
    }

    @Override
    public ResponseEnvelope<String> deleteProject(Long id) {

        repository.deleteById(id);

        return ResponseEnvelope.<String>builder()
                .data("Deleted")
                .message("Project deleted successfully")
                .status(200)
                .build();
    }
}