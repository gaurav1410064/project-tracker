package com.project.tracker.project_tracker.dao;

import com.project.tracker.project_tracker.entity.Team;

import java.util.List;

public interface TeamDAO {
    List<Team> getAllTeams();
    Team getTeamById(Integer id);
    Team saveTeam(Team team);
    void deleteTeam(Integer id);
    Team getTeamByEmailAndPassword(String email, String password);
}
