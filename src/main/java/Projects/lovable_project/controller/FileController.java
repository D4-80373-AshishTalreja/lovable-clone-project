package Projects.lovable_project.controller;


import Projects.lovable_project.dto.Files.FileContentResponse;
import Projects.lovable_project.dto.Files.FileTreeResponse;
import Projects.lovable_project.service.FileService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects/{projectId}/files")
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class FileController {

     FileService fileService;

    @GetMapping("/")
    public ResponseEntity<FileTreeResponse> getFileTree(@PathVariable  Long projectId){
            Long userId = 1L;
            return ResponseEntity.ok(fileService.getFileTree(userId,projectId));

    }
    @GetMapping("/{*path}")
    public ResponseEntity<FileContentResponse> getFile(
            @PathVariable Long projectId,
            @PathVariable String path
    ){
        Long userId = 1L;
        return ResponseEntity.ok(fileService.getFileContent(projectId,userId,path));
    }

}
