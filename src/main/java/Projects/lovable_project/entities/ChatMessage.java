package Projects.lovable_project.entities;

import java.time.Instant;

public class ChatMessage {

    Long id;
    ChatSession chatSession;
    String content;
    String toolcalls;  // JSON array of tools calls

    Integer tokensUsed;
    Instant createdAt;




}
