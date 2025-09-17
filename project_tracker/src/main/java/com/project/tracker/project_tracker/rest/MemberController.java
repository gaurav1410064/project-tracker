package com.project.tracker.project_tracker.rest;

import com.project.tracker.project_tracker.dao.MemberDAO;
import com.project.tracker.project_tracker.entity.ErrorResponse;
import com.project.tracker.project_tracker.entity.Member;
import com.project.tracker.project_tracker.service.ItemNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;




import java.util.List;

@RestController
@RequestMapping("/members")
@CrossOrigin("*")
public class MemberController {

    private final MemberDAO memberDAO;

    public MemberController(MemberDAO theMemberDAO) {
        memberDAO = theMemberDAO;
    }

    @GetMapping("/all")
    public List<Member> getMembers() {
        return memberDAO.getAllMembers();
    }

    @GetMapping("/{memberId}")
    public Member getMembers(@PathVariable Integer memberId) {
        return memberDAO.getMemberById(memberId);
    }

    @GetMapping("/member/{projectId}")
    public List<Member> getMemberByProjectId(@PathVariable Integer projectId) {
        List<Member> member = memberDAO.getMemberByProjectId(projectId);
        if (member == null) {
            throw new ItemNotFoundException("Member not found with id: " + projectId);
        }
        return memberDAO.getMemberByProjectId(projectId);
    }

    @PostMapping("/add")
    public Member getMembers(@RequestBody Member member) {
        member.setId(0);
        return memberDAO.saveMember(member);
    }

    @PostMapping("/authMember")
    public Member authMembers(@RequestBody Member member) {
        Member authMember = memberDAO.getMemberByEmailAndPassword(member.getMemberEmail(), member.getMemberPassword());
        if (authMember == null) {
            throw new ItemNotFoundException("Member not found with email: " + member.getMemberEmail());
        }
        return memberDAO.getMemberByEmailAndPassword(member.getMemberEmail(), member.getMemberPassword());
    }

    @PutMapping("/update")
    public Member updateMembers(@RequestBody Member member) {
        Member dMember = memberDAO.getMemberById(member.getId());
        if (dMember == null) {
            throw new ItemNotFoundException("Member not found with id: " + member.getId());
        }
        return memberDAO.saveMember(member);
    }

    @DeleteMapping("/{memberId}")
    public String deleteMembers(@PathVariable Integer memberId) {
        Member member = memberDAO.getMemberById(memberId);
        if (member == null) {
            throw new ItemNotFoundException("Member not found with id: " + memberId);
        }
        memberDAO.deleteMember(memberId);
        return "deleted member successfully!";
    }
    @ExceptionHandler
    public ResponseEntity<ErrorResponse> handleException(ItemNotFoundException exc) {
        ErrorResponse error = new ErrorResponse();
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(exc.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}
