package com.project.tracker.project_tracker.rest;

import com.project.tracker.project_tracker.dao.TeamDAO;
import com.project.tracker.project_tracker.entity.ErrorResponse;
import com.project.tracker.project_tracker.entity.Team;
import com.project.tracker.project_tracker.service.ItemNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teams")
@CrossOrigin("*")
public class TeamController {
    private final TeamDAO teamDAO;

    public TeamController(TeamDAO theTeamDAO) {
        teamDAO = theTeamDAO;
    }

    @GetMapping("/all")
    public List<Team> getTeams() {
        return teamDAO.getAllTeams();
    }

    @GetMapping("/{teamId}")
    public Team getTeams(@PathVariable Integer teamId) {
        return teamDAO.getTeamById(teamId);
    }

    @PostMapping("/add")
    public Team getTeams(@RequestBody Team team) {
        team.setId(0);
        return teamDAO.saveTeam(team);
    }

    @PostMapping("/auth")
    public Team authTeams(@RequestBody Team team) {
        Team authTeam = teamDAO.getTeamByEmailAndPassword(team.getEmail(), team.getPassword());
        if (authTeam == null) {
            throw new ItemNotFoundException("Team not found with email: " + team.getEmail());
        }
        return teamDAO.getTeamByEmailAndPassword(team.getEmail(), team.getPassword());
    }

    @PutMapping("/update")
    public Team updateTeams(@RequestBody Team team) {
        Team dTeam = teamDAO.getTeamById(team.getId());
        if (dTeam == null) {
            throw new ItemNotFoundException("Team not found with id: " + team.getId());
        }
        return teamDAO.saveTeam(team);
    }

    @DeleteMapping("/{teamId}")
    public String deleteTeams(@PathVariable Integer teamId) {
        Team team = teamDAO.getTeamById(teamId);
        if (team == null) {
            throw new ItemNotFoundException("Team not found with id: " + teamId);
        }
        teamDAO.deleteTeam(teamId);
        return "deleted team successfully!";
    }

    @ExceptionHandler
    public ResponseEntity<ErrorResponse> handleException(ItemNotFoundException exc) {
        ErrorResponse error = new ErrorResponse();
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(exc.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}
