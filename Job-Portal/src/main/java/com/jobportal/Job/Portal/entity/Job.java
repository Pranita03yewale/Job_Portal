package com.jobportal.Job.Portal.entity;

import lombok.Data;

@Data
public class Job {
	private Long id;
    private String title;
    private String company;
    private String location;
    private String description;
    
    public Job(Long id, String title, String company, String location, String description) {
        this.id = id;
        this.title = title;
        this.company = company;
        this.location = location;
        this.description = description;
    }
}
