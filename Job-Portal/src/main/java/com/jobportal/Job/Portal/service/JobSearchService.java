package com.jobportal.Job.Portal.service;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.jobportal.Job.Portal.entity.Job;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobSearchService {
	private final List<Job> jobDatabase = new ArrayList<>();

    public JobSearchService() {
        jobDatabase.add(new Job(1L, "Software Engineer", "Google", "Mumbai", "Cloud application development."));
        jobDatabase.add(new Job(2L, "Data Analyst", "Amazon", "Bangalore", "Analyze customer data."));
        jobDatabase.add(new Job(3L, "Frontend Developer", "Microsoft", "Hyderabad", "Build scalable UI components."));
    }

    public List<Job> searchJobs(String query, String location) {
        return jobDatabase.stream()
                .filter(job -> job.getTitle().toLowerCase().contains(query.toLowerCase()) &&
                               job.getLocation().toLowerCase().contains(location.toLowerCase()))
                .collect(Collectors.toList());
    }

}
