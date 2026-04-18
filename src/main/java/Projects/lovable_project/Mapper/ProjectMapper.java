package Projects.lovable_project.Mapper;


import Projects.lovable_project.dto.Member.MemberResponse;
import Projects.lovable_project.dto.project.ProjectResponse;
import Projects.lovable_project.dto.project.ProjectSummaryResponse;
import Projects.lovable_project.entities.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ProjectMapper {
//    @Mapping(target = "owner", source = "owner")
    ProjectResponse toProjectResponse(Project project);

    ProjectSummaryResponse toProjectSummaryResponse(Project project);


}
