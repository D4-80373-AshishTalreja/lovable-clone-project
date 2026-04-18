package Projects.lovable_project.service.impl;

import Projects.lovable_project.Mapper.ProjectMapper;
import Projects.lovable_project.Mapper.ProjectMemberMapper;
import Projects.lovable_project.Repository.ProjectMemberRepository;
import Projects.lovable_project.Repository.ProjectRepository;
import Projects.lovable_project.Repository.UserRepository;
import Projects.lovable_project.dto.Member.InviteMemberRequest;
import Projects.lovable_project.dto.Member.MemberResponse;
import Projects.lovable_project.entities.Project;
import Projects.lovable_project.entities.ProjectMember;
import Projects.lovable_project.entities.ProjectMemberId;
import Projects.lovable_project.entities.User;
import Projects.lovable_project.service.ProjectMemberService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class ProjectMemberServiceImpl implements ProjectMemberService {

    ProjectMemberRepository projectMemberRepository;
    ProjectRepository projectRepository;
    ProjectMemberMapper projectMemberMapper;
    UserRepository userRepository;

    @Override
    public List<MemberResponse> getProjectMembers(Long projectId, Long userId) {
        // get the owner first as owner is also the project member.
        Project project = projectRepository.findAccessibleProjectBtyId(projectId, userId).orElseThrow();
        List<MemberResponse> memberResponses = new ArrayList<>();
        memberResponses.add(projectMemberMapper.toMemberRespoonseFromProjectOwner(project.getOwner()));
        List<MemberResponse> projectMembers = projectMemberRepository.findByIdProjectId(projectId)
                .stream().map(projectMemberMapper::toMemberResponseFromProjectMember).toList();
        memberResponses.addAll(projectMembers);
        return memberResponses;

    }

    @Override
    public MemberResponse inviteMember(Long projectId, Long userId, InviteMemberRequest request) {
        Project project = projectRepository.findAccessibleProjectBtyId(projectId, userId).orElseThrow();
        if(!(project.getOwner().getId().equals(userId))){
                throw new RuntimeException("Not allowed"); // user other than owner is getting invited
        }
        User invitee = userRepository.findByEmail(request.email()).orElseThrow();
        if(invitee.getId().equals(userId)){
                throw new RuntimeException("cannot invite yourself"); // owner inviting himself
        }
        ProjectMemberId projectMemberId = new ProjectMemberId(projectId,invitee.getId());
        if(projectMemberRepository.existsById(projectMemberId)){
            throw new RuntimeException("User already member of this project");
        }

        ProjectMember member = ProjectMember.builder()
                .id(projectMemberId)
                .project(project)
                .user(invitee)
                .role(request.role())
                .invitedAt(Instant.now())
                .build();

        projectMemberRepository.save(member);
        return projectMemberMapper.toMemberResponseFromProjectMember(member);
    }

    @Override
    public MemberResponse updateMemberDetails(Long memberId, Long projectId, InviteMemberRequest request) {
        return null;
    }

    @Override
    public MemberResponse deleteMemberDetails(Long memberId, Long projectId) {
        return null;
    }
}
