package jar;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class Index {

    @GetMapping("/")
    public String get() {
        return "Hello from Spring Boot!";
    }

}