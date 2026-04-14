package Projects.lovable_project.service;


import Projects.lovable_project.dto.Files.FileContentResponse;
import Projects.lovable_project.dto.Files.FileTreeResponse;
import org.springframework.stereotype.Service;

@Service
public interface FileService {
    FileTreeResponse getFileTree(Long userId, Long projectId);

    FileContentResponse getFileContent(Long projectId, Long userId, String path);
}
