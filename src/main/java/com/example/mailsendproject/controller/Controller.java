package com.example.mailsendproject.controller;


import com.example.mailsendproject.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    private final AuthService authService;

    public Controller(AuthService authService){
        this.authService = authService;
    }

    @GetMapping("/login") //http://localhost:8080/login
    public String login(@RequestParam String username,
                        @RequestParam String password,
    //http://localhost:8080/login?username=USERNAME&password=PASSWORD
                        HttpServletRequest request) {

        String ipAddress = request.getRemoteAddr(); //İP ünvanı almaq üçün
        //0:0:0:0:0:0:0:1   // IPv6 formatı
        return authService.login(username, password, ipAddress);
    }
}