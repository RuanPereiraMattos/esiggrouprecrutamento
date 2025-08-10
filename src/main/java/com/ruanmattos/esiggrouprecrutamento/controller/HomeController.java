package com.ruanmattos.esiggrouprecrutamento.controller;

import com.google.gson.Gson;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Date;

@Controller
@RequestMapping
public class HomeController {

    @GetMapping("/")
    public String index(){
        return "index.html";
    }

    @GetMapping("/time")
    public String time(){
        Date date = new Date(System.currentTimeMillis());
        System.out.println(date);
        return new Gson().toJson(date);
    }
    
    @GetMapping("/pessoas")
    public String getPessoas(){
        return "Pessoas";
    }

}
