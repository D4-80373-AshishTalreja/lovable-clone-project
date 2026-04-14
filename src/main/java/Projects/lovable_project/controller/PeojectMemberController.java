package Projects.lovable_project.controller;


import Projects.lovable_project.dto.Member.InviteMemberRequest;
import Projects.lovable_project.dto.Member.MemberResponse;
import Projects.lovable_project.service.ProjectMemberService;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ap/projects/{projectId}/members")
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class PeojectMemberController {

          ProjectMemberService projectMemberService;
         @GetMapping
         public ResponseEntity<List<MemberResponse>> getMemberResponse(@PathVariable Long projectId ){
                Long userId = 1L;
                return ResponseEntity.ok(projectMemberService.getProjectMembers(projectId,userId));
         }

         @PostMapping
            public ResponseEntity<MemberResponse> inviteMember(
                    @PathVariable Long projectId,
                    @RequestBody InviteMemberRequest request
         ){
                Long userId = 1L;
                return  ResponseEntity.status(HttpStatus.CREATED)
                        .body(projectMemberService.inviteMember(projectId,userId,request));
         }

         @PatchMapping("/{memberId}")
        public ResponseEntity<MemberResponse> updateMemberRole(
                @PathVariable Long memberId,
                @PathVariable Long projectId,
                @RequestBody  InviteMemberRequest request
         ){
                 return ResponseEntity.ok(projectMemberService.updateMemberDetails(memberId,projectId,request));
         }


    @DeleteMapping("/{memberId}")
    public ResponseEntity<MemberResponse> deleteMemberRole(
            @PathVariable Long memberId,
            @PathVariable Long projectId
    ){
        return ResponseEntity.ok(projectMemberService.deleteMemberDetails(memberId,projectId));
    }
}
