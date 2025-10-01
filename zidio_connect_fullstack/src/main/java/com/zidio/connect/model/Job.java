
package com.zidio.connect.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
public class Job {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String company;
    @Column(length=2000)
    private String description;
    private LocalDateTime postedAt;

    public Job(){}
    public Job(String title, String company, String description){
        this.title=title;this.company=company;this.description=description;this.postedAt=LocalDateTime.now();
    }
    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getTitle(){return title;}
    public void setTitle(String title){this.title=title;}
    public String getCompany(){return company;}
    public void setCompany(String company){this.company=company;}
    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}
    public LocalDateTime getPostedAt(){return postedAt;}
    public void setPostedAt(LocalDateTime postedAt){this.postedAt=postedAt;}
}
