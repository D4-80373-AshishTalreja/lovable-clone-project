package Projects.lovable_project.dto;

public record AuthResponce(
        String token,
        UserProfileResponse user
) {
}
