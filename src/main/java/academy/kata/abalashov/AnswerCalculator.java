package academy.kata.abalashov;

import academy.kata.abalashov.model.User;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

public class AnswerCalculator {
    private static final String apiEndpoint = "http://94.198.50.185:7081/api/users";
    private static final RestTemplate restTemplate = new RestTemplate();
    private String jsessionId;
    
    private HttpHeaders GetJsessionIdHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.COOKIE, "JSESSIONID="+jsessionId);
        return headers;
    }
    
    private String getSessionId() {
        ResponseEntity<User[]> response = restTemplate.getForEntity(apiEndpoint, User[].class);
        return Arrays.stream(
                response.getHeaders()
                    .get("Set-Cookie").get(0)
                    .split(";"))
            .findFirst().get()
            .replace("JSESSIONID="," ");
    }
    
    private String getSaveUserAnswer(User user) {
        HttpEntity<User> entity = new HttpEntity<>(user, GetJsessionIdHeaders());
        return restTemplate.exchange(
            apiEndpoint,
            HttpMethod.POST,
            entity,
            String.class
        ).getBody();
    }
    
    private String getUpdateUserAnswer(User user) {
        return restTemplate.exchange(
            apiEndpoint,
            HttpMethod.PUT,
            new HttpEntity<>(user, GetJsessionIdHeaders()),
            String.class
        ).getBody();
    }
    
    private String getDeleteUserAnswer(Long id) {
        return restTemplate.exchange(
            apiEndpoint + "/" + id,
            HttpMethod.DELETE,
            new HttpEntity<>(null, GetJsessionIdHeaders()),
            String.class
        ).getBody();
    }
    
    
    public String getAnswer() {
        User userForSave = new User(3L, "James", "Brown", (byte) 27);
        User userForUpdate = new User(3L, "Thomas", "Shelby", (byte) 27);
        jsessionId = getSessionId();
        StringBuilder answer = new StringBuilder();
        answer.append(getSaveUserAnswer(userForSave));
        answer.append(getUpdateUserAnswer(userForUpdate));
        answer.append(getDeleteUserAnswer(3L));
        return answer.toString();
    }
}
