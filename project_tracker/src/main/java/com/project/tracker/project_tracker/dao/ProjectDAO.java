package com.project.tracker.project_tracker.dao;

import com.project.tracker.project_tracker.entity.Project;
import com.project.tracker.project_tracker.entity.Team;

import java.util.List;

public interface ProjectDAO {
    List<Project> getAllProjects();
    Project getProjectById(Integer id);
    Project getProjectByTeamId(Integer id);
    Project saveProject(Project project);
    void deleteProject(Integer id);
}
