
package com.zidio_connection_Controller;

import java.io.File;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zidio_connection_DTO.EmailRequestDTO;
import com.zidio_connection_Service.EmailService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/notification")
@RequiredArgsConstructor
public class NotificationController {

	
	@Autowired
	private EmailService emailService;
	
	
	@PostMapping("/send")
	public ResponseEntity<String>send(@RequestBody EmailRequestDTO dto){
		emailService.sendEmail(dto);
		return ResponseEntity.ok("EmailSent Successfully");
	}
	
	@PostMapping("/sene-invoice")
	public ResponseEntity<String> sendInvoice(@RequestBody EmailRequestDTO dto,@RequestParam String filePath) throws IOException{
		
		File file = new File(filePath);

	    if (!file.exists()) {
	        return ResponseEntity.badRequest().body("File not found at path: " + filePath);
	    }
		emailService.sendEmailWithAttachmentFile(dto,file);
		return ResponseEntity.ok("Invoice Email sent Successfully");
		
	}
	
}
