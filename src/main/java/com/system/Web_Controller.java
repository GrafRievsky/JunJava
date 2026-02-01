package com.system;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller 
public class Web_Controller {
    @GetMapping("/") 
    public String home(){
        return "web_home";
    }
}
