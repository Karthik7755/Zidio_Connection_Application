package com.zidio_connection_Controller;

import java.time.LocalDateTime;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidio_connection_Entity.ChatSupport;

@RestController
@RequestMapping("/support")
public class ChatSupportController 
{
	@MessageMapping("/sendMessage")
	@SendTo("/messages")
	public ChatSupport sendMessages(ChatSupport support)
	{
		support.setTimeStamp(LocalDateTime.now());
		return support;
	}
	

}
