package Projects.lovable_project.entities;

import java.time.Instant;

public class ProjectMember {
    ProjectMemberId id;
    Project project;
    User user;
    ProjectRole role;
    Instant invitedAt;
    Instant acceptedAt;
}
