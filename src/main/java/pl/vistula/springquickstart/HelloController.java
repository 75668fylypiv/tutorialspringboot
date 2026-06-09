package pl.vistula.springquickstart;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public Message hello(@RequestParam(defaultValue = "Guest") String name) {
        return new Message("Hello " + name);
    }
}
