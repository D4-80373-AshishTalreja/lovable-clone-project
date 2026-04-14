package Projects.lovable_project.dto;

public record UserProfileResponse(
        Long id,
        String name,
        String email,
        String avatoarUrl
) {
}
