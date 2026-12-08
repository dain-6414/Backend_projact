package com.dongyang.articleProjectC.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {
    @GetMapping("/")
    public String home(){
        return "index";
    }

    @GetMapping("/intro")
    public String in(){
        return "intro";
    }

    @GetMapping("/search")
    public String mainSearch(@RequestParam("mainSearch") String keyword){
        System.out.println("querystring : "+ keyword);
        return "";
    }

}
