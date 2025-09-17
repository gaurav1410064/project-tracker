package com.project.tracker.project_tracker.dao;

import com.project.tracker.project_tracker.entity.Team;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TeamDAOImpl implements TeamDAO {

    EntityManager entityManager;

    public TeamDAOImpl(EntityManager theEntityManager) {
        entityManager = theEntityManager;
    }

    @Override
    public List<Team> getAllTeams() {
        // create a query
        TypedQuery<Team> theQuery = entityManager.createQuery("from Team", Team.class);
        return theQuery.getResultList();
    }

    @Override
    public Team getTeamById(Integer id) {
        return entityManager.find(Team.class, id);
    }

    @Override
    @Transactional
    public Team saveTeam(Team team) {
        return entityManager.merge(team);
    }

    @Override
    @Transactional
    public void deleteTeam(Integer id) {
        Team team = entityManager.find(Team.class, id);
        entityManager.remove(team);
    }

    @Override
    public Team getTeamByEmailAndPassword(String email, String password) {
        String query = "email='"+email+"' AND password='"+password+"'";
        TypedQuery<Team> theQuery = entityManager.createQuery(
                "FROM Team WHERE " + query, Team.class);
        List<Team> teams = theQuery.getResultList();
        if(!teams.isEmpty()) {
            return teams.get(0);
        }
        return null;
    }
}
