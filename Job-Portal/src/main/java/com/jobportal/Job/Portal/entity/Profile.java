package com.jobportal.Job.Portal.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.jobportal.Job.Portal.dto.Certification;
import com.jobportal.Job.Portal.dto.Experience;
import com.jobportal.Job.Portal.dto.ProfileDTO;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Profile {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	private String email;
	private String jobTitle;
	private String company;
	private String location;
	private String about;
	private List<String> skills;
	@OneToMany(mappedBy = "profile", cascade = CascadeType.ALL)
	private List<Experience> experiences;
	
	@OneToMany(mappedBy = "profile", cascade = CascadeType.ALL)
	private List<Certification>certifications;
	
	
	public ProfileDTO toDTO() {
		return new ProfileDTO(this.id,this.email, this.jobTitle,this.company, this.location, this.about, this.skills, this.experiences, this.certifications);
	}

}
