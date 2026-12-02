package com.promit.expensetracker;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.promit.models.Expense;

import jakarta.servlet.http.HttpServletRequest;

@Controller 
public class HomeController {
    @GetMapping({"/","/home"})
    public String homePage(HttpServletRequest request, Model model) {
        // Optional: Pass dynamic data to the HTML page
        model.addAttribute("pageTitle", "Welcome to Spring Boot");
        // Returns src/main/resources/templates/home.html
        return "home"; 
    }

    @GetMapping("/expenses")
    public String greeting(HttpServletRequest request, Model model) {
        return "expenses"; // Resolves to templates/greeting.html
    }

}
