package Projects.lovable_project.service;

import Projects.lovable_project.dto.Usage.TodayUsageResponse;
import org.springframework.stereotype.Service;

@Service
public interface UsageService {
    
    TodayUsageResponse getTodayUsageOfUser(Long userId);
}
