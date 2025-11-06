package com.fiap.marketplace.Cp6_Java.user.controller;

import com.fiap.marketplace.Cp6_Java.user.dto.UserCreateDTO;
import com.fiap.marketplace.Cp6_Java.user.enums.UserRole;
import com.fiap.marketplace.Cp6_Java.user.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/new")
    public String showCreateUserForm(Model model) {
        model.addAttribute("user", new UserCreateDTO());
        model.addAttribute("roles", UserRole.values());
        return "admin/user-form";
    }

    @PostMapping("/save")
    public String saveUser(@ModelAttribute("user") UserCreateDTO userDTO) {
        try {
            userService.createUser(userDTO);
        } catch (IllegalArgumentException e) {
        }
        return "redirect:/admin/users/list";
    }

    @GetMapping("/list")
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "admin/user-list";
    }
}