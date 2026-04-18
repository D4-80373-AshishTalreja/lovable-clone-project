package Projects.lovable_project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignUpRequest(

        @Size(min = 1,max=30)
        String name,
        @Email
        @NotBlank
        String email,
        @Size(min = 4)
        String password) {
}
