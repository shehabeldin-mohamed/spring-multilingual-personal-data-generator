package com.spring.tpo06.Model;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainPage {

    @GetMapping("/MainPage")
    public String MainPage() {
        return "MainPage";
    }
}
