package Projects.lovable_project.service;

import Projects.lovable_project.dto.AuthResponce;
import Projects.lovable_project.dto.LongRequest;
import Projects.lovable_project.dto.SignUpRequest;
import org.springframework.stereotype.Service;


public interface AuthService {
    AuthResponce signUp(SignUpRequest request);

    AuthResponce Login(LongRequest request);
}
