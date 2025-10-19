package com.zidio_connection_Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidio_connection_DTO.RecruiterDTO;
import com.zidio_connection_Entity.Recruiter;
import com.zidio_connection_Repository.RecruiterRepository;

@Service
public class RecruiterService {
	
	@Autowired
	private RecruiterRepository recruiterRepo;
	
	
	public Recruiter createOrUpdateProfile(Long userId,RecruiterDTO dto) {
		
		Recruiter recruiter = new Recruiter();
		
		recruiter.setUserid(userId);
		recruiter.setEmail(dto.email);
		recruiter.setContactnumber(dto.contactNumber);
		recruiter.setCompanyName(dto.companyName);
		recruiter.setWebsite(dto.website);
		
		
		return recruiterRepo.save(recruiter);
	}

	public Recruiter getbyUserId(Long userId) {
		return recruiterRepo.findByuserId(userId).orElseThrow(()-> new RuntimeException("Recruiter not found"));
	}
}

