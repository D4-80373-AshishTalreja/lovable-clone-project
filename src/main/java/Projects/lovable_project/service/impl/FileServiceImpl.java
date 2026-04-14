package Projects.lovable_project.service.impl;

import Projects.lovable_project.dto.Files.FileContentResponse;
import Projects.lovable_project.dto.Files.FileTreeResponse;
import Projects.lovable_project.service.FileService;
import org.springframework.stereotype.Service;

@Service
public class FileServiceImpl implements FileService {
    @Override
    public FileTreeResponse getFileTree(Long userId, Long projectId) {
        return null;
    }

    @Override
    public FileContentResponse getFileContent(Long projectId, Long userId, String path) {
        return null;
    }
}
