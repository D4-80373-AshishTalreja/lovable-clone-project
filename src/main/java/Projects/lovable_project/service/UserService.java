package Projects.lovable_project.service;

import Projects.lovable_project.dto.ProfileResponse;
import Projects.lovable_project.dto.UserProfileResponse;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    UserProfileResponse getProfileInfo(Long userId);
}
