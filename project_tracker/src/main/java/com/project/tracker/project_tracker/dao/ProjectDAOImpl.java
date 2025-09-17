package com.project.tracker.project_tracker.dao;

import com.project.tracker.project_tracker.entity.Project;
import com.project.tracker.project_tracker.entity.Team;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProjectDAOImpl implements ProjectDAO {

    EntityManager entityManager;

    public ProjectDAOImpl(EntityManager theEntityManager) {
        entityManager = theEntityManager;
    }

    @Override
    public List<Project> getAllProjects() {
        // create a query
        TypedQuery<Project> theQuery = entityManager.createQuery("from Project", Project.class);
        return theQuery.getResultList();
    }


    @Override
    public Project getProjectById(Integer id) {return entityManager.find(Project.class, id);}

    @Override
    public Project getProjectByTeamId(Integer teamId) {
        String query = "teamId="+teamId;
        TypedQuery<Project> theQuery = entityManager.createQuery(
                "FROM Project WHERE " + query, Project.class);
        List<Project> projects = theQuery.getResultList();
        if(!projects.isEmpty()) {
            return projects.get(0);
        }
        return null;
    }

    @Override
    @Transactional
    public Project saveProject(Project project) {
        return entityManager.merge(project);
    }

    @Override
    @Transactional
    public void deleteProject(Integer id) {
        Project project = entityManager.find(Project.class, id);
        entityManager.remove(project);
    }
}
