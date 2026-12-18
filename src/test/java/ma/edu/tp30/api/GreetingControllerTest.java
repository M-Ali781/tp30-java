package ma.edu.tp30.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GreetingController.class)
class GreetingControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void greetingEndpointReturnsPersonalizedMessage() throws Exception {
        mockMvc.perform(get("/api/greetings/Ali"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Bonjour, Ali !"))
                .andExpect(jsonPath("$.service").value("tp30-jenkins-cicd"));
    }
}
