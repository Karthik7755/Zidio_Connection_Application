package com.zidio_connection_Service;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidio_connection_Entity.AdminActionLog;
import com.zidio_connection_Repository.AdminActionRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class AdminActionService
{
	@Autowired
	private AdminActionRepository adminActionRepo;
	
	public AdminActionLog performanceAction(AdminActionLog dto)
	{
		AdminActionLog admin=new AdminActionLog();
		
	    admin.setAdminId(dto.getAdminId());
	    admin.setTargteruserId(dto.getTargteruserId());
	    admin.setAction(dto.getAction());
	    admin.setTimeStamp(LocalDateTime.now());
	    
	    return adminActionRepo.save(admin);
	}
	public List<AdminActionLog>getActionAdminLog(String adminId)
	{
		return adminActionRepo.findByAdminId(adminId);	
	}
	public List<AdminActionLog>getActionByUser(String targteruserId)
	{
		return adminActionRepo.findByTargetUserId(targteruserId);
	}
	

}
