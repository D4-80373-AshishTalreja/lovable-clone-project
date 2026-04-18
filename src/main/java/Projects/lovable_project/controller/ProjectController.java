package Projects.lovable_project.controller;


import Projects.lovable_project.dto.project.ProjectRequest;
import Projects.lovable_project.dto.project.ProjectResponse;
import Projects.lovable_project.dto.project.ProjectSummaryResponse;
import Projects.lovable_project.service.ProjectService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.Filter;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class ProjectController {

        ProjectService projectService;

    @PostMapping("/createProject")
    public ResponseEntity<ProjectResponse> createProject(@RequestBody @Valid ProjectRequest projectrequest){
        Long userId = 1L;
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(userId,projectrequest));
    }
        @GetMapping("/myProjects")
        public ResponseEntity<List<ProjectSummaryResponse>> getMyProject(){
            Long userId = 1L;
            return ResponseEntity.ok(projectService.getUserProjects(userId));
        }


        @GetMapping("/{id}")
        public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id){
              Long userId = 1L;
              return ResponseEntity.ok(projectService.getUserProjectsById(id,userId));
        }

        @PatchMapping("/{id}")
        public ResponseEntity<ProjectResponse> updateProject(@PathVariable Long id,@RequestBody @Valid ProjectRequest projectRequest){
            Long userId = 1L;
            return ResponseEntity.status(HttpStatus.OK).body(projectService.updateProject(id,projectRequest,userId));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteProject(@PathVariable Long id){
            Long userId = 1L;
            projectService.softDelete(userId,id);
            return ResponseEntity.noContent().build();
        }
}
