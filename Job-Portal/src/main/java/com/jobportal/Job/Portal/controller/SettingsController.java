package com.jobportal.Job.Portal.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SettingsController {
	 @GetMapping("/settings")
	    public String settingsPage(HttpSession session, Model model) {
	        String username = (String) session.getAttribute("loggedUser");
	        model.addAttribute("username", username);
	        return "settings";
	    }

	    @PostMapping("/update-profile")
	    public String updateProfile(@RequestParam String username, @RequestParam String email, HttpSession session) {
	        session.setAttribute("loggedUser", username);
	        return "redirect:/settings?updated";
	    }

}
