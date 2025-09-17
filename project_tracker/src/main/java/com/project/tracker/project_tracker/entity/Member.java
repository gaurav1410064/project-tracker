package com.project.tracker.project_tracker.entity;


import jakarta.persistence.*;

@Entity
@Table(name="member")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "member_name")
    private String memberName;

    @Column(name = "member_email")
    private String memberEmail;

    @Column(name = "member_password")
    private String memberPassword;

    @Column(name = "mob_no")
    private String mobileNo;

    @Column(name = "image")
    private String image;

    @Column(name = "member_description")
    private String description;

    @Column(name = "project_id")
    private int projectId;

    @Column(name = "team_id")
    private int teamId;

    public Member(){

    }

    public Member(String memberName, String memberEmail, String memberPassword, String mobileNo, String image, String description, int projectId, int teamId) {
        this.memberName = memberName;
        this.memberEmail = memberEmail;
        this.memberPassword = memberPassword;
        this.mobileNo = mobileNo;
        this.image = image;
        this.description = description;
        this.projectId = projectId;
        this.teamId = teamId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getMemberEmail() {
        return memberEmail;
    }

    public void setMemberEmail(String memberEmail) {
        this.memberEmail = memberEmail;
    }

    public String getMemberPassword() {return memberPassword; }

    public void setMemberPassword(String memberPassword) {this.memberPassword = memberPassword; }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        System.out.println("Setting teamId to: " + teamId);
        this.teamId = teamId;
    }

    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", memberName='" + memberName + '\'' +
                ", memberEmail='" + memberEmail + '\'' +
                ", memberPassword='" + memberPassword + '\'' +
                ", mobileNo='" + mobileNo + '\'' +
                ", image='" + image + '\'' +
                ", description='" + description + '\'' +
                ", projectId=" + projectId +
                ", teamId=" + teamId +
                '}';
    }
}
