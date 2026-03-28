package com.example.KadReserv;


import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.stereotype.Controller
public class Controller {



    @GetMapping("/")
    public String getMain() {
        return "main.html";
    }

}
