package Projects.lovable_project.dto.Usage;

public record TodayUsageResponse(
        int tokenUsed,
        int tokensLimit,
        int previewsRunning,
        int previewsLimit

) {
}
