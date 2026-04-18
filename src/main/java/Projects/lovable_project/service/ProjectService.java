package Projects.lovable_project.service;

import Projects.lovable_project.dto.project.ProjectRequest;
import Projects.lovable_project.dto.project.ProjectResponse;
import Projects.lovable_project.dto.project.ProjectSummaryResponse;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.List;

@Service
public interface ProjectService {
    List<ProjectSummaryResponse> getUserProjects(Long userId);
    ProjectResponse getUserProjectsById(Long id,Long userId);

     ProjectResponse createProject(Long userId, ProjectRequest projectrequest);

     ProjectResponse updateProject(Long id,ProjectRequest projectRequest, Long userId);

    void softDelete(Long userId, Long id);
}
