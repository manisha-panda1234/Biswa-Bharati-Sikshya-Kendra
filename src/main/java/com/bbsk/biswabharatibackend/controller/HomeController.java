package com.bbsk.biswabharatibackend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "Welcome to Biswa Bharati Sikshya Kendra Website!";
    }

    @GetMapping("/admin-login")
    public String adminLogin() {
        return "admin-login";
    }
    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin-dashboard";
    }

}