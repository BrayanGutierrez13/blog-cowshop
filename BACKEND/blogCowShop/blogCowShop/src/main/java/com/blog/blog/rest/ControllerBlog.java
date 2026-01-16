package com.blog.blog.rest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;


@Controller
//@RequestMapping("/api")
public class ControllerBlog {

    @GetMapping("/")
    public String saludo(){
        return "index.html";
    }
}
