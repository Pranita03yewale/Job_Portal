package com.jobportal.Job.Portal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jobportal.Job.Portal.entity.User;
import com.jobportal.Job.Portal.repository.UserRepository;
import com.jobportal.Job.Portal.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class JobPortalController {
	@Autowired
	private UserService userService;
	
	@Autowired
	private UserRepository userRepository;

	public void setUserService(UserService userService) {
		this.userService = userService;
	}
	@GetMapping("/")
	public String getIndex() {
		return "Index";
	}
	
	@GetMapping("/home")
    public String home(Model model,  HttpSession session) {
		String username = (String) session.getAttribute("loggedUser");

        if (username == null) {
            return "redirect:/login"; // Redirect to login if user is not authenticated
        }

        model.addAttribute("username", username);
        return "Home";
    }
	
	@GetMapping("/singup")
	public String getSingUp(Model model) {
		model.addAttribute("regi", new User());
		return "Singup";
	}
	
	@PostMapping("/submit")
	public  String submitForm(@ModelAttribute("regi") User user, Model model) {
	    if (userService.emailExists(user.getEmail())) {
	        model.addAttribute("error", "This email is already registered. Please log in or use a different email.");
	        return "Index";
	    }
	    
	   
	    userService.saveUser(user);
	    return "Login"; 
	}

	@GetMapping("/login")
	    public String loginPage() {
	        return "login"; 
	    }
	
	@PostMapping("/logedin")
    public String login(@RequestParam String email, @RequestParam String password, HttpSession session) {
        User user = userRepository.findByEmail(email);
        
        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("loggedUser", user.getName()); // Store username in session
            return "redirect:/home"; // Redirect to home page
        }

        return "redirect:/login?error"; // Redirect back to login if failed
    }
	
	@GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Clear session data
        return "redirect:/login?logout"; // Redirect back to login page with logout message
    }


}
