package Projects.lovable_project.service.impl;

import Projects.lovable_project.Mapper.ProjectMapper;
import Projects.lovable_project.Repository.ProjectRepository;
import Projects.lovable_project.Repository.UserRepository;
import Projects.lovable_project.dto.project.ProjectRequest;
import Projects.lovable_project.dto.project.ProjectResponse;
import Projects.lovable_project.dto.project.ProjectSummaryResponse;
import Projects.lovable_project.entities.Project;
import Projects.lovable_project.entities.User;
import Projects.lovable_project.error.ResoueceNotFoundException;
import Projects.lovable_project.service.ProjectService;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;



@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@RequiredArgsConstructor
@Service
public class ProjectServiceImpl implements ProjectService {

    ProjectRepository projectRepository;
    UserRepository userRepository;
    ProjectMapper projectMapper;


    @Override
    public ProjectResponse createProject(Long userId, ProjectRequest projectrequest) {
         User owner = userRepository.findById(userId).orElseThrow(() -> new ResoueceNotFoundException("User",userId.toString()));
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

    public ProjectResponse getUserProjectsById(Long id,Long userId){
        Project project = projectRepository.findAccessibleProjectBtyId(id,userId).orElseThrow(() ->
                new ResoueceNotFoundException("Project",id.toString())
        );
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public ProjectResponse updateProject(Long id,ProjectRequest projectRequest, Long userId) {
            Project project = projectRepository.findAccessibleProjectBtyId(id,userId).orElseThrow();
            project.setName(projectRequest.name());
            project = projectRepository.save(project);
            return projectMapper.toProjectResponse(project);
    }

    @Override
    public void softDelete(Long userId, Long id) {
        Project project = projectRepository.findAccessibleProjectBtyId(id,userId).orElseThrow();
        if(!project.getOwner().getId().equals(userId)){
            throw new RuntimeException("Only owners can delete the project");
        }
        project.setDeletedAt(Instant.now());
        projectRepository.save(project);

    }
}
