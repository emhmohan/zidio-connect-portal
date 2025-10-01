
package com.zidio.connect.model;

import javax.persistence.*;

@Entity
@Table(name = "applications")
public class Application {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Job job;
    @ManyToOne
    private User user;
    private String resumePath;
    private String status; // APPLIED, SHORTLISTED, REJECTED

    public Application(){}
    public Application(Job job, User user, String resumePath){
        this.job=job;this.user=user;this.resumePath=resumePath;this.status="APPLIED";
    }
    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Job getJob(){return job;}
    public void setJob(Job job){this.job=job;}
    public User getUser(){return user;}
    public void setUser(User user){this.user=user;}
    public String getResumePath(){return resumePath;}
    public void setResumePath(String resumePath){this.resumePath=resumePath;}
    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}
}
