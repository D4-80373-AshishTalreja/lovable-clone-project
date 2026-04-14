package Projects.lovable_project.entities;

import java.time.Instant;

public class UsageLog {
         Long id;
         User userId;
         Project projectId;
         String action;
         Integer tokensUsed;
         Integer durationMs;
         String metaData;// json of model used ot prompt used
         Instant createdAt;
}
