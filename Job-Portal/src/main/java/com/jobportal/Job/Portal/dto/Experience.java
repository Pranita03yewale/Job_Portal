package com.jobportal.Job.Portal.dto;

import java.time.LocalDateTime;

import com.jobportal.Job.Portal.entity.Profile;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Experience {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	private String title;
	private String company;
	private String location;
	private LocalDateTime startDate;
	private LocalDateTime endDate;
	private Boolean working ;
	private String description;
	
	@ManyToOne
    @JoinColumn(name = "profile_id", nullable = false)  // Foreign Key
    private Profile profile;
}
