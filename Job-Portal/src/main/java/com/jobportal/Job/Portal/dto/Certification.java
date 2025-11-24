package com.jobportal.Job.Portal.dto;

import java.time.LocalDate;

import java.time.LocalDateTime;

import com.jobportal.Job.Portal.entity.Profile;

import jakarta.persistence.Embeddable;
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
public class Certification {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

	private String name;
	private String issuer;
	private LocalDateTime issueDate;
	private String certificateId;
	
	@ManyToOne
    @JoinColumn(name = "profile_id", nullable = false)  // Foreign Key
    private Profile profile;

}
