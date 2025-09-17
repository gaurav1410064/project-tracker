package com.project.tracker.project_tracker.rest;

import com.project.tracker.project_tracker.dao.ProjectDAO;
import com.project.tracker.project_tracker.dao.TeamDAO;
import com.project.tracker.project_tracker.entity.ErrorResponse;
import com.project.tracker.project_tracker.entity.Project;
import com.project.tracker.project_tracker.entity.Team;
import com.project.tracker.project_tracker.service.ItemNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/project")
@CrossOrigin("*")
public class ProjectController {

    private final ProjectDAO projectDAO;

    public ProjectController(ProjectDAO theProjectDAO) {
        projectDAO = theProjectDAO;
    }

    @GetMapping("/all")
    public List<Project> getProjects() {
        return projectDAO.getAllProjects();
    }

    @GetMapping("/{projectId}")
    public Project getProjects(@PathVariable Integer projectId) {
        return projectDAO.getProjectById(projectId);
    }

    @GetMapping("/team/{teamId}")
    public Project getProjectByTeamId(@PathVariable Integer teamId) {
        Project project = projectDAO.getProjectByTeamId(teamId);
        if (project == null) {
            throw new ItemNotFoundException("Project not found with id: " + teamId);
        }
        return projectDAO.getProjectByTeamId(teamId);
    }

    @PostMapping("/add")
    public Project getProjects(@RequestBody Project project) {
        project.setId(0);
        return projectDAO.saveProject(project);
    }

    @PutMapping("/update")
    public Project updateProjects(@RequestBody Project project) {
        Project dProject = projectDAO.getProjectById(project.getId());
        if (dProject == null) {
            throw new ItemNotFoundException("Team not found with id: " + project.getId());
        }
        return projectDAO.saveProject(project);
    }

    @DeleteMapping("/{projectId}")
    public String deleteProjects(@PathVariable Integer projectId) {
        Project project = projectDAO.getProjectById(projectId);
        if (project == null) {
            throw new ItemNotFoundException("Team not found with id: " + projectId);
        }
        projectDAO.deleteProject(projectId);
        return "deleted Project successfully!";
    }

    @ExceptionHandler
    public ResponseEntity<ErrorResponse> handleException(ItemNotFoundException exc) {
        ErrorResponse error = new ErrorResponse();
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(exc.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}
