package Projects.lovable_project.dto.Plan;

import Projects.lovable_project.entities.Plan;

public record PlanResponse(
        Long id,
        String name,
        String  stripId,
        Integer maxProjects,
        Integer maxTokenPerDay,
        Integer maxPreviews,
        Boolean unlimitedAI,
        Boolean active

)  {

}
