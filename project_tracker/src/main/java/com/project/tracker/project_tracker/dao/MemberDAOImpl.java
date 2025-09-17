package com.project.tracker.project_tracker.dao;


import com.project.tracker.project_tracker.entity.Member;
import com.project.tracker.project_tracker.entity.Team;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MemberDAOImpl implements  MemberDAO {

    EntityManager entityManager;

    public  MemberDAOImpl(EntityManager theEntityManager) {
        entityManager = theEntityManager;
    }

    @Override
    public List<Member> getAllMembers() {
        // create a query
        TypedQuery<Member> theQuery = entityManager.createQuery("from  Member",  Member.class);
        return theQuery.getResultList();
    }

    @Override
    public Member getMemberById(Integer id) {
        return entityManager.find(Member.class, id);
    }

    @Override
    public List<Member> getMemberByProjectId(Integer projectId) {
        String query = "projectId="+projectId;
        TypedQuery<Member> theQuery = entityManager.createQuery(
                "FROM Member WHERE " + query, Member.class);
        List<Member> members = theQuery.getResultList();
        if(!members.isEmpty()) {
            return members;
        }
        return null;
    }

    @Override
    @Transactional
    public Member saveMember(Member member) {
        return entityManager.merge(member);
    }

    @Override
    @Transactional
    public void deleteMember(Integer id) {
        Member member = entityManager.find(Member.class, id);
        entityManager.remove(member);
    }

    @Override
    public Member getMemberByEmailAndPassword(String memberEmail, String memberPassword) {
        String query = "memberEmail='"+memberEmail+"' AND memberPassword='"+memberPassword+"'";
        TypedQuery<Member> theQuery = entityManager.createQuery(
                "FROM Member WHERE " + query, Member.class);
        List<Member> members = theQuery.getResultList();
        if(!members.isEmpty()) {
            return members.get(0);
        }
        return null;
    }
}

