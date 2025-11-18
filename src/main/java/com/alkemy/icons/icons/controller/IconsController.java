package com.alkemy.icons.icons.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class IconsController {
    
    @GetMapping("/hola")
    public String Saludo(){
        return "Hola Mundo";
    }
    
}
