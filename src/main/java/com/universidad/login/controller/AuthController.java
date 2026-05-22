package com.universidad.login.controller;

import com.universidad.login.model.RegistroDTO;
import com.universidad.login.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {
    private final UsuarioService usuarioService;
    
    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    
    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }
    
    @GetMapping("/registro")
    public String registroForm(Model model) {
        model.addAttribute("registroDTO", new RegistroDTO());
        return "auth/registro";
    }
    
    @PostMapping("/registro")
    public String registrarUsuario(@ModelAttribute RegistroDTO registroDTO, Model model) {
        boolean exito = usuarioService.registrarUsuario(registroDTO);
        if (!exito) {
            model.addAttribute("error", "El nombre de usuario ya existe");
            return "auth/registro";
        }
        return "redirect:/auth/login?registroExitoso";
    }
    
    @GetMapping("/error")
    public String error() {
        return "auth/error";
    }
}