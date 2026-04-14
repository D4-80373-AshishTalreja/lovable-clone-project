package Projects.lovable_project.entities;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;


@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProjectFiles {

    Long id;
    Project project;
    String filePath;
    String fileName;
    String minIoObjectKey;
    Instant createdAt;
    Instant updatedAt;
    User createdBy;
    User updatedBy;


}
