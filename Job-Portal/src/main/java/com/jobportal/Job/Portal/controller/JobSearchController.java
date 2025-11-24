package com.jobportal.Job.Portal.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.Job.Portal.entity.Job;
import com.jobportal.Job.Portal.service.JobSearchService;



import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/jobs")
public class JobSearchController {
	private final JobSearchService jobSearchService;

    public JobSearchController(JobSearchService jobSearchService) {
        this.jobSearchService = jobSearchService;
    }

    @GetMapping("/search")
    public String searchJobs(@RequestParam String query, @RequestParam String location, Model model) {
        List<Job> jobs = jobSearchService.searchJobs(query, location);
        model.addAttribute("jobs", jobs);
        return "search-results"; // Thymeleaf template
    }
}
