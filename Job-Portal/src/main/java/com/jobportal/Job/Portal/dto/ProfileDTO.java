package com.jobportal.Job.Portal.dto;

import java.util.List;
import com.jobportal.Job.Portal.entity.Profile;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfileDTO {
	    private Long id;
	    private String email;
	    private String jobTitle;
	    private String company;
	    private String location;
	    private String about;
	    private List<String> skills;
	    private List<Experience> experiences;
	    private List<Certification> certifications;

	    // Convert DTO to Entity
	    public Profile toEntity() {
	        Profile profile = new Profile();
	        profile.setId(this.id);
	        profile.setEmail(this.email);
	        profile.setJobTitle(this.jobTitle);
	        profile.setCompany(this.company);
	        profile.setLocation(this.location);
	        profile.setAbout(this.about);
	        profile.setSkills(this.skills);
	        profile.setExperiences(this.experiences);
	        profile.setCertifications(this.certifications);
	        return profile;
	    }

	    // Convert Entity to DTO
	    public static ProfileDTO fromEntity(Profile profile) {
	        return new ProfileDTO(
	            profile.getId(),
	            profile.getEmail(),
	            profile.getJobTitle(),
	            profile.getCompany(),
	            profile.getLocation(),
	            profile.getAbout(),
	            profile.getSkills(),
	            profile.getExperiences(),
	            profile.getCertifications()
	        );
	    }

}
