package Projects.lovable_project.dto.Member;

import Projects.lovable_project.entities.ProjectRole;

import java.time.Instant;

public record MemberResponse(

        Long userId,
        String email,
        String name,
        String avatoarUrl,
        ProjectRole projectRole,
        Instant invitedAt
) {
}
