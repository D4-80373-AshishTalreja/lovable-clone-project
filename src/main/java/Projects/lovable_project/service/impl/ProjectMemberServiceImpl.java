package Projects.lovable_project.service.impl;

import Projects.lovable_project.dto.Member.InviteMemberRequest;
import Projects.lovable_project.dto.Member.MemberResponse;
import Projects.lovable_project.service.ProjectMemberService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProjectMemberServiceImpl implements ProjectMemberService {
    @Override
    public List<MemberResponse> getProjectMembers(Long projectId, Long userId) {
        return null;
    }

    @Override
    public MemberResponse inviteMember(Long projectId, Long userId, InviteMemberRequest request) {
        return null;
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
