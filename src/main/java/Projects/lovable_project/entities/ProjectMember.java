package Projects.lovable_project.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "project_members")
@Builder
@Getter
@Setter
public class ProjectMember {

    @EmbeddedId
    ProjectMemberId id;
    @ManyToOne
    @MapsId("projectId")
    Project project;
    @ManyToOne
    @MapsId("userId")
    User user;
    ProjectRole role;
    Instant invitedAt;
    Instant acceptedAt;
}
