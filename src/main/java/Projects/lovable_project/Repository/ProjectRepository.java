package Projects.lovable_project.Repository;


import Projects.lovable_project.dto.project.ProjectSummaryResponse;
import Projects.lovable_project.entities.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project,Long> {

    @Query("""
                SELECT p FROM Project p
                WHERE p.owner_id = :userId
                AND DELETED_AT IS NULL
                ORDER BY DESC
            """)
    List<Project> findAllProjects(@Param("userId") Long userId);
}
