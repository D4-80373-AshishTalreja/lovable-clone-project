package Projects.lovable_project.Mapper;


import Projects.lovable_project.dto.Member.MemberResponse;
import Projects.lovable_project.entities.Project;
import Projects.lovable_project.entities.ProjectMember;
import Projects.lovable_project.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring")
public interface ProjectMemberMapper  {

    @Mapping(target = "userId",source = "id")
    @Mapping(target = "projectRole",constant = "OWNER")
    MemberResponse toMemberRespoonseFromProjectOwner(User owner);

    MemberResponse toMemberResponseFromProjectMember(ProjectMember projectMember);


}
