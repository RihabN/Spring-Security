package com.example.demo.controllers;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.entities.Role;
import com.example.demo.entities.User;
import com.example.demo.repositories.RoleRepository;
import com.example.demo.repositories.UserRepository;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

@Controller
@RequestMapping("/accounts/")
public class AccountController {
    
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    
    @Autowired
    private JavaMailSender javaMailSender;
    
    @Autowired
    public AccountController(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }
    
    @GetMapping("list")
    public String listUsers(Model model) {
        List<User> users = (List<User>) userRepository.findAll();
        long nbr = userRepository.count();
        if(users.size() == 0)
            users = null;
        model.addAttribute("users", users);
        model.addAttribute("nbr", nbr);
        return "user/listUsers";
    }
    
    @GetMapping("enable/{id}/{email}")
    public String enableUserAccount(@PathVariable("id") int id, 
                                    @PathVariable("email") String email) {
        sendEmail(email, true);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid User Id:" + id));
        user.setActive(1);
        userRepository.save(user);
        return "redirect:../../list";
    }
    
    @GetMapping("disable/{id}/{email}")
    public String disableUserAccount(@PathVariable("id") int id, 
                                     @PathVariable("email") String email) {
        sendEmail(email, false);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid User Id:" + id));
        user.setActive(0);
        userRepository.save(user);
        return "redirect:../../list";
    }
    
    @PostMapping("updateRole")
    public String updateUserRole(@RequestParam("id") int id,
                                 @RequestParam("newrole") String newRole) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid User Id:" + id));
        Role userRole = roleRepository.findByRole(newRole);
        user.setRoles(new HashSet<Role>(Arrays.asList(userRole)));
        userRepository.save(user);
        return "redirect:list";
    }
    
    void sendEmail(String email, boolean state) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo(email);
            if(state == true) {
                msg.setSubject("Account Has Been Activated");
                msg.setText("Hello, Your account has been activated. " +
                           "You can log in: http://localhost:8088/login" +
                           "\n Best Regards!");
            } else {
                msg.setSubject("Account Has Been Deactivated");
                msg.setText("Hello, Your account has been deactivated.");
            }
            javaMailSender.send(msg);
        } catch (Exception e) {
            System.out.println("Error sending email: " + e.getMessage());
        }
    }
}
