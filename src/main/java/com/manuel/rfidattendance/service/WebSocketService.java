package com.manuel.rfidattendance.service;
import com.manuel.rfidattendance.response.BusLocationMessage;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class WebSocketService {
    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    // Broadcast bus location to all subscribers
    public void broadcastBusLocation(BusLocationMessage message) {
        messagingTemplate.convertAndSend("/topic/bus-location", message);
    }
}
