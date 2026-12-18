package ma.edu.tp30.api;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class GreetingController {
    @GetMapping("/greetings/{name}")
    public Map<String, String> greet(@PathVariable String name) {
        return Map.of("message", "Bonjour, " + name + " !", "service", "tp30-jenkins-cicd");
    }
}
