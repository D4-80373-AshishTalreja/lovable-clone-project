package Projects.lovable_project.service.impl;

import Projects.lovable_project.dto.Usage.TodayUsageResponse;
import Projects.lovable_project.service.UsageService;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {
    @Override
    public TodayUsageResponse getTodayUsageOfUser(Long userId) {
        return null;
    }
}
