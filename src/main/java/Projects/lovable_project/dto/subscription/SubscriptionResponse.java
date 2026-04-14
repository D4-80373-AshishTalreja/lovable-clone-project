package Projects.lovable_project.dto.subscription;

import Projects.lovable_project.dto.Plan.PlanResponse;

import java.time.Instant;

public record SubscriptionResponse(
        PlanResponse planResponse,
        String status,
        Instant periodEnd,
        Long takenUsedThisCycle

) {
}
