package com.shivam.chatApp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

//What it means:
//@Configuration: This class is a Spring configuration class.
//
//@EnableWebSocketMessageBroker: Enables WebSocket support and activates STOMP (Simple Text Oriented Messaging Protocol) — which is a protocol used over WebSockets for structured messaging.
//
//WebSocketMessageBrokerConfigurer: You're implementing this interface to customize WebSocket settings.

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

//    📝 Explanation:
//
//    This is the endpoint where clients (like your React frontend on localhost:3000) connect to start WebSocket communication.
//
//    "/chat" → The WebSocket connection URL. Your frontend will connect to ws://localhost:8080/chat.
//
//    setAllowedOrigins(...) → Allows CORS from React frontend.
//
//.withSockJS() → Enables fallback to SockJS if WebSocket is not supported in the browser (e.g., old browsers or behind some proxies/firewalls). It makes your app more robust.

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
    registry.addEndpoint("/chat").setAllowedOrigins("http://localhost:5173").withSockJS();
    }



//    📝 Explanation:
//
//      ✅ config.enableSimpleBroker("/topic");
//    This enables an in-memory message broker.
//
//    Messages sent to /topic/** will be broadcast to all subscribed clients.
//
// Example: If a client subscribes to /topic/room1, any message sent there will be received by all connected clients on that topic.
//
// ✅ config.setApplicationDestinationPrefixes("/app");
// Messages sent from the client to the server should start with /app.
//
// Spring will route these messages to your @MessageMapping controller methods.

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        config.enableSimpleBroker("/topic");
        config.setApplicationDestinationPrefixes("/app");

    }
}
