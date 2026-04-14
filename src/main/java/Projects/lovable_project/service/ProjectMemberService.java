package Projects.lovable_project.service;

import Projects.lovable_project.dto.Member.InviteMemberRequest;
import Projects.lovable_project.dto.Member.MemberResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProjectMemberService {
    List<MemberResponse> getProjectMembers(Long projectId, Long userId);

    MemberResponse inviteMember(Long projectId, Long userId, InviteMemberRequest request);

    MemberResponse updateMemberDetails(Long memberId, Long projectId, InviteMemberRequest request);

    MemberResponse deleteMemberDetails(Long memberId, Long projectId);
}
