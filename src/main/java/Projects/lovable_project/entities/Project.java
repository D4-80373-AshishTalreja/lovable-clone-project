package Projects.lovable_project.entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;


@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "projects",
        indexes = {
                @Index(name = "idx_project_updated_at_desc",columnList = "updatedAt"),
                @Index(name = "idx_project_deleted_at",columnList = "deletedAt")
        }
)
@Builder
@Getter
@Setter
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long projectId;
    @Column(name = "Name",nullable = false)
    String name;

    @ManyToOne
    @JoinColumn(name = "owner_id",nullable = false)
    User owner;

    @Builder.Default
    Boolean isPublic = false;

    @CreationTimestamp
    Instant createdAt;

    Instant deletedAt;

    @UpdateTimestamp
    Instant updatedAt;


}
