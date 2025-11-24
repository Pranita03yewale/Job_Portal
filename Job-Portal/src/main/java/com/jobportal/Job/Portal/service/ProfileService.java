package com.jobportal.Job.Portal.service;

import java.util.ArrayList;

import javax.swing.text.Utilities;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobportal.Job.Portal.dto.ProfileDTO;
import com.jobportal.Job.Portal.entity.Profile;
import com.jobportal.Job.Portal.exception.JobPortalException;
import com.jobportal.Job.Portal.repository.ProfileRepository;

@Service
public class ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    public void setProfileRepository(ProfileRepository profileRepository) {
		this.profileRepository = profileRepository;
	}
    public Profile getProfile(int userId) {
        return profileRepository.findByUserId(userId).orElse(null);
    }

    public Profile getProfile(String email) {
        return profileRepository.findByEmail(email).orElse(null);
    }

    public Profile saveProfile(Profile profile) {
        return profileRepository.save(profile);
    }
	// Create Profile
//    public Long createProfile(String email) {
//        Profile profile = new Profile();
//        profile.setEmail(email);
//        profile.setSkills(new ArrayList<>());
//        profile.setCertifications(new ArrayList<>());
//        profileRepository.save(profile);
//        Profile savedProfile = profileRepository.save(profile);
//        return savedProfile.getId();
//    }

    // Get Profile by ID
//    public ProfileDTO getProfile(Long id) throws JobPortalException {
//        Profile profile = profileRepository.findById(id)
//            .orElseThrow(() -> new JobPortalException("Profile not found with ID: " + id));
//        return ProfileDTO.fromEntity(profile); // Convert Entity to DTO
//    }
//
//    // Update Profile
//    public ProfileDTO updateProfile(ProfileDTO profileDTO) throws JobPortalException {
//        Profile existingProfile = profileRepository.findById(profileDTO.getId())
//            .orElseThrow(() -> new JobPortalException("Profile not found with ID: " + profileDTO.getId()));
//
//        // Update fields
//        existingProfile.setEmail(profileDTO.getEmail());
//        existingProfile.setSkills(profileDTO.getSkills());
//        existingProfile.setCertifications(profileDTO.getCertifications());
//
//        profileRepository.save(existingProfile);
//        return ProfileDTO.fromEntity(existingProfile); // Convert Entity to DTO after saving
//    }
    
    
    public Profile updateProfile(Profile updatedProfile) {
        Profile existingProfile = profileRepository.findByEmail(updatedProfile.getEmail())
            .orElseThrow(() -> new RuntimeException("Profile not found!"));

        existingProfile.setLocation(updatedProfile.getLocation());
        existingProfile.setAbout(updatedProfile.getAbout());
        existingProfile.setSkills(updatedProfile.getSkills());
        existingProfile.setCertifications(updatedProfile.getCertifications());

        return profileRepository.save(existingProfile); // Update profile
    }
}