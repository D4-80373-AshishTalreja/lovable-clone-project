package Projects.lovable_project.dto.Files;

import java.util.List;

public record FileTreeResponse(
        List<FileNode> files
) {
}
