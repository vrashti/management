package com.emp.management.service;

import com.emp.management.dto.ProjectDTO;
import com.emp.management.dto.ResponseEnvelope;


import java.util.List;

public interface ProjectService {

    ResponseEnvelope<ProjectDTO> createProject(ProjectDTO dto);

    ResponseEnvelope<List<ProjectDTO>> getAllProjects();

    ResponseEnvelope<String> deleteProject(Long id);
}