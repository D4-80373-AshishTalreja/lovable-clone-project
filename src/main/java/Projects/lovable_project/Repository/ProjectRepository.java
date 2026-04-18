package Projects.lovable_project.Repository;


import Projects.lovable_project.dto.project.ProjectSummaryResponse;
import Projects.lovable_project.entities.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project,Long> {
    @Query("""
                SELECT p FROM Project p
                WHERE p.owner.id = :userId
                AND p.deletedAt IS NULL
                ORDER BY p.createdAt DESC
            """)
    List<Project> findAllProjects(@Param("userId") Long userId);


    @Query("""
                SELECT p FROM Project p
                LEFT JOIN FETCH p.owner
                WHERE p.id = :projectId
                AND p.deletedAt IS NULL
                AND p.owner.id = :userId
            """)
    Optional<Project> findAccessibleProjectBtyId(@Param("projectId") Long projectId,
                                                 @Param("userId") Long userId);

}
