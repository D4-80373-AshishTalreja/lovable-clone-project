package Projects.lovable_project.dto.Member;

import Projects.lovable_project.entities.ProjectRole;

public record InviteMemberRequest(

        String email,
        ProjectRole role
) {
}
