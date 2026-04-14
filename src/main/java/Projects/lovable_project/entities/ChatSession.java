package Projects.lovable_project.entities;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;


@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatSession {
    String title;
    User user;
    Project project;
    Instant createdAt;
    Instant deletedAt;
    Instant UpdatedAt;
}
