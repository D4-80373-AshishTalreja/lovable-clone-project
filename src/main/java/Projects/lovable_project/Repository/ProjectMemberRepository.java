package Projects.lovable_project.Repository;

import Projects.lovable_project.entities.Project;
import Projects.lovable_project.entities.ProjectMember;
import Projects.lovable_project.entities.ProjectMemberId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ProjectMemberRepository extends JpaRepository<ProjectMember, ProjectMemberId> {

    List<ProjectMember> findByIdProjectId(Long projectId);

}
