package Chatbot.demo.Controller;
import Chatbot.demo.Service.DialogFlowService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class MessageController {
    @Autowired
    private DialogFlowService dialogFlowService;
    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat")
    public void handleMessage(@Payload String message) throws Exception {
        System.out.println("Received: " + message);
        String answer = dialogFlowService.detectIntent(message);
        System.out.println("answer: " +  answer );
        messagingTemplate.convertAndSend("/topic/messages", answer);

    }
    @PostConstruct
    public void test() {
        messagingTemplate.convertAndSend("/topic/messages", "TEST MESSAGE");
    }
}