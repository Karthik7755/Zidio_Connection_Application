package com.zidio_connection_Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidio_connection_DTO.JobseekerDTO;
import com.zidio_connection_Entity.Jobseeker;
import com.zidio_connection_Service.JobseekerService;

@RestController
@RequestMapping("api/jobseekers")
public class JobseekerController {

	@Autowired
	private JobseekerService jobseekerService;
	 
	
	@PostMapping("/createProfile/{userId}")
	public ResponseEntity<Jobseeker>createJobseekerProfile(@RequestBody JobseekerDTO dto ,Long userId){
		return ResponseEntity.ok(jobseekerService.createJobseekerProfile(userId, dto));
	}
	
	@GetMapping("/getProfile/{userId}")
	public ResponseEntity<Jobseeker>getJobseekerProfile(@PathVariable Long userId){
		return ResponseEntity.ok(jobseekerService.getJobseekerProfile(userId));
	}
}
