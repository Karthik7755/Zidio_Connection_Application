package com.zidio_connection_Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidio_connection_Entity.AdminActionLog;
import com.zidio_connection_Service.AdminActionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admins")
@RequiredArgsConstructor

public class AdminActionController {
@Autowired
private AdminActionService adminService;

@PostMapping("/action")
public ResponseEntity<AdminActionLog>perform(@RequestBody AdminActionLog dto)
{
	return ResponseEntity.ok(adminService.performanceAction(dto));
	
}


@GetMapping("/logs/admin/{adminId}")
public ResponseEntity<List<AdminActionLog>>logsByAdmin(@PathVariable String adminId){
	return ResponseEntity.ok(adminService.getActionAdminLog(adminId));
}


@GetMapping("/logs/user/{userId}")
public ResponseEntity<List<AdminActionLog>>logsByUser(@PathVariable String userId){
	return ResponseEntity.ok(adminService.getActionByUser(userId));
}


}
