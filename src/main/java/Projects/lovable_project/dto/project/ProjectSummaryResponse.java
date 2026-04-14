package Projects.lovable_project.dto.project;

import java.time.Instant;

public record ProjectSummaryResponse(
        Long projectId,
        String name,
        Instant createdAt,
        Instant updatedAt

) {

}
