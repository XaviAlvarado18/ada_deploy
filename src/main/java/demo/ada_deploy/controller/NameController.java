package demo.ada_deploy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NameController {

    @GetMapping("/my-name")
    public String getMyName() {
        return "Javier🚀"; // cambia por tu nombre real
    }
}
