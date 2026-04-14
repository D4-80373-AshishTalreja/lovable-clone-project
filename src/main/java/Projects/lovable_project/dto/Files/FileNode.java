package Projects.lovable_project.dto.Files;

import java.time.Instant;

public record FileNode(
        String path,
        Instant modifiedAt,
        Long size,
        String type

) {
}
