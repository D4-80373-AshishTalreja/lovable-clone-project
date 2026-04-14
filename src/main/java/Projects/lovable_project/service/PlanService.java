package Projects.lovable_project.service;

import Projects.lovable_project.dto.Plan.PlanResponse;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface PlanService {
    public List<PlanResponse> getAllActivePlans();
}
