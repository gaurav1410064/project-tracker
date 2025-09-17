package com.project.tracker.project_tracker.entity;

import jakarta.persistence.*;

@Entity
@Table(name="project")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "project_name")
    private String projectName;

    @Column(name = "image_URL")
    private String imageUrl;

    @Column(name = "project_description")
    private String projectDescription;

    @Column(name = "team_id")
    private int teamId;

    public Project(){

    }

    public Project(String projectName, String imageUrl, String projectDescription, int teamId) {
        this.projectName = projectName;
        this.imageUrl = imageUrl;
        this.projectDescription = projectDescription;
        this.teamId = teamId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getProjectDescription() {
        return projectDescription;
    }

    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }

    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    @Override
    public String toString() {
        return "Project{" +
                "id=" + id +
                ", projectName='" + projectName + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", projectDescription='" + projectDescription + '\'' +
                ", teamId=" + teamId +
                '}';
    }
}
