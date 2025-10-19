package com.zidio_connection_DTO;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminActionDTO 
{
	private String adminId;
	private String targteruserId;
	private String action;
	public String getAdminId() {
		return adminId;
	}
	public void setAdminId(String adminId) {
		this.adminId = adminId;
	}
	public String getTargteruserId() {
		return targteruserId;
	}
	public void setTargteruserId(String targteruserId) {
		this.targteruserId = targteruserId;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	} 

}
