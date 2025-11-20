package fr.actuelburo.cv.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CvController {

    @GetMapping("/")
    public String cv() {
        return "cv";
    }
}
