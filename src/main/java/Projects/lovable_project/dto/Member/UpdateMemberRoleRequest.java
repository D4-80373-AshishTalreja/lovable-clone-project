package Projects.lovable_project.dto.Member;

import Projects.lovable_project.entities.ProjectRole;
import jakarta.validation.constraints.NotNull;

public record UpdateMemberRoleRequest(

        @NotNull
        ProjectRole role
) {
}
