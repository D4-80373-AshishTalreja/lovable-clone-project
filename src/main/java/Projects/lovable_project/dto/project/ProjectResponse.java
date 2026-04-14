package Projects.lovable_project.dto.project;

import Projects.lovable_project.dto.UserProfileResponse;
import Projects.lovable_project.entities.User;

import java.time.Instant;

public record ProjectResponse(
        Long projectId,
        String name,
        Instant createdAt,
        Instant updatedAt,
        UserProfileResponse owner
) {
}
