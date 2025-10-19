package com.zidio_connection_Entity;

import jakarta.persistence.*;


@Entity
@Table(name="jobseekers")
public class Jobseeker {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private Long userId;
	private String jobseekerFullName;
	private String jobseekerEmail;
	private String universityName;
	private String educatinalStream;
	private String passoutYear;
	private String skils;
	private String resumeUrl;
	private String certificateJpg;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getJobseekerFullName() {
		return jobseekerFullName;
	}
	public void setJobseekerFullName(String jobseekerFullName) {
		this.jobseekerFullName = jobseekerFullName;
	}
	public String getJobseekerEmail() {
		return jobseekerEmail;
	}
	public void setJobseekerEmail(String jobseekerEmail) {
		this.jobseekerEmail = jobseekerEmail;
	}
	public String getUniversityName() {
		return universityName;
	}
	public void setUniversityName(String universityName) {
		this.universityName = universityName;
	}
	public String getEducatinalStream() {
		return educatinalStream;
	}
	public void setEducatinalStream(String educatinalStream) {
		this.educatinalStream = educatinalStream;
	}
	public String getPassoutYear() {
		return passoutYear;
	}
	public void setPassoutYear(String passoutYear) {
		this.passoutYear = passoutYear;
	}
	public String getSkils() {
		return skils;
	}
	public void setSkils(String skils) {
		this.skils = skils;
	}
	public String getResumeUrl() {
		return resumeUrl;
	}
	public void setResumeUrl(String resumeUrl) {
		this.resumeUrl = resumeUrl;
	}
	public String getCertificateJpg() {
		return certificateJpg;
	}
	public void setCertificateJpg(String certificateJpg) {
		this.certificateJpg = certificateJpg;
	}
	
	

}
