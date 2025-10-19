package com.zidio_connection_Security;

import java.net.http.WebSocket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

import com.zidio_connection_Service.ChatSupportService;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer
{
	@Autowired
	private  ChatSupportService chatSupportService;
	
	public  WebSocketConfig(ChatSupportService chatSupportService)
	{
		this.chatSupportService=chatSupportService;
	}
	
	
	
	
	public void registerStompEndpoints(StompEndpointRegistry register)
	{
		chatSupportService.logConnection("Registration stomp endpoint");
		register.addEndpoint("/ws-chat").setAllowedOriginPatterns("*").withSockJS();
	}
public void configureMessageBroker(MessageBrokerRegistry register)

{
	chatSupportService.logConnection("Configuring Message Broker");
	register.enableSimpleBroker("/topic");
	register.setApplicationDestinationPrefixes("/app");
}
}
