package com.zidio_connection_Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidio_connection_DTO.RecruiterDTO;
import com.zidio_connection_Entity.Recruiter;
import com.zidio_connection_Service.RecruiterService;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {
	
	@Autowired
	private RecruiterService recruiterService;
	
	
	@PostMapping("/profile/{userId}")
	public ResponseEntity<Recruiter> createorUpdate(@PathVariable Long userId, @RequestBody RecruiterDTO dto) {
		
		return ResponseEntity.ok(recruiterService.createOrUpdateProfile(userId, dto));
	}

	@GetMapping("profile/{userId}")
	public ResponseEntity<Recruiter>getRecruiterProfile(@PathVariable Long userId){
		
		return ResponseEntity.ok(recruiterService.getbyUserId(userId));
	}
}
