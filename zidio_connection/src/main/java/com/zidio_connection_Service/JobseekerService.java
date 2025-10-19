package com.zidio_connection_Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidio_connection_DTO.JobseekerDTO;
import com.zidio_connection_Entity.Jobseeker;
import com.zidio_connection_Repository.JobseekerRepository;

@Service
public class JobseekerService {
	
	@Autowired
	private JobseekerRepository jobseekerRepo;
	
	
	public Jobseeker createJobseekerProfile(Long userId , JobseekerDTO dto) {
		
		Jobseeker jobseek = new Jobseeker();
		jobseek.setUserId(userId);
		jobseek.setJobseekerFullName(dto.getJobseekerFullName());
		jobseek.setJobseekerEmail(dto.getJobseekerEmail());
		jobseek.setUniversityName(dto.getUniversityName());
		jobseek.setEducatinalStream(dto.getEducatinalStream());
		jobseek.setPassoutYear(dto.getPassoutYear());
		jobseek.setResumeUrl(dto.getResumeUrl());
		jobseek.setCertificateJpg(dto.getCertificateJpg());
		
		return jobseekerRepo.save(jobseek);
		
		
	}
	
	public Jobseeker getJobseekerProfile(Long userId) {
		return jobseekerRepo.findByuserId(userId)
				.orElseThrow(()-> new RuntimeException("Jobseeker not found"));
	}

}

