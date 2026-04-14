package Projects.lovable_project.service.impl;

import Projects.lovable_project.Mapper.ProjectMapper;
import Projects.lovable_project.Repository.ProjectRepository;
import Projects.lovable_project.Repository.UserRepository;
import Projects.lovable_project.dto.project.ProjectRequest;
import Projects.lovable_project.dto.project.ProjectResponse;
import Projects.lovable_project.dto.project.ProjectSummaryResponse;
import Projects.lovable_project.entities.Project;
import Projects.lovable_project.entities.User;
import Projects.lovable_project.service.ProjectService;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    ProjectRepository projectRepository;
    UserRepository userRepository;
    ProjectMapper projectMapper;


    @Override
    public ProjectResponse createProject(Long userId, ProjectRequest projectrequest) {
         User owner = userRepository.findById(userId).orElseThrow();
         Project project = Project.builder()
                 .name(projectrequest.name())
                 .owner(owner)
                 .build();
         project = projectRepository.save(project);
         return projectMapper.toProjectResponse(project);
    }

    @Override
    public List<ProjectSummaryResponse> getUserProjects(Long userId) {
            return projectRepository.findAllProjects(userId)
                    .stream().map(projectMapper::toProjectSummaryResponse)
                    .collect(Collectors.toList());
    }

    @Override
    public ProjectResponse getProject(Long id, Long userId) {
        return null;
    }


    @Override
    public ProjectResponse updateProject(ProjectRequest projectRequest, Long userId) {
        return null;
    }

    @Override
    public void softDelete(Long userId, Long id) {

    }
}
