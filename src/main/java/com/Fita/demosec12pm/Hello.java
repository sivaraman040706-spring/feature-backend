package com.Fita.demosec12pm;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

    @GetMapping("/home")

    public String great(HttpServletRequest req){

        return "Hello this is spring security" + req.getSession().getId();
    }

}
