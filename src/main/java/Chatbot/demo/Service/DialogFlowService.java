package Chatbot.demo.Service;

import com.google.auth.oauth2.GoogleCredentials;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.FileInputStream;
import java.util.Collections;
import java.util.Map;

@Service
public class DialogFlowService {

    private static final String PROJECT_ID = "chatbot-rdux";
    private static final String SESSION_ID = "interactcx";

    public String detectIntent(String userText) throws Exception {

        // 1. Load credentials
        GoogleCredentials credentials = GoogleCredentials
                .fromStream(new FileInputStream(System.getenv("GOOGLE_APPLICATION_CREDENTIALS")))
                .createScoped(Collections.singleton("https://www.googleapis.com/auth/cloud-platform"));

        credentials.refreshIfExpired();
        String accessToken = credentials.getAccessToken().getTokenValue();

        // 2. Endpoint
        String url = String.format(
                "https://dialogflow.googleapis.com/v2/projects/%s/agent/sessions/%s:detectIntent",
                PROJECT_ID, SESSION_ID
        );

        // 3. Request body
        Map<String, Object> requestBody = Map.of(
                "query_input", Map.of(
                        "text", Map.of(
                                "text", userText,
                                "language_code", "en"
                        )
                )
        );

        // 4. Headers
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        // 5. Call API
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                String.class
        );

        return formatResponse(response.getBody());
    }

    private String formatResponse(String response){

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response);

        return root.path("queryResult")
                .path("fulfillmentText")
                .asText();
    }
}