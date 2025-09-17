package com.project.tracker.project_tracker.dao;

import com.project.tracker.project_tracker.entity.Member;
import com.project.tracker.project_tracker.entity.Team;

import java.util.List;

public interface MemberDAO {
    List<Member> getAllMembers();
    Member getMemberById(Integer id);
    List<Member> getMemberByProjectId(Integer id);
    Member saveMember(Member member);
    void deleteMember(Integer id);
    Member getMemberByEmailAndPassword(String memberEmail, String memberPassword);
}

