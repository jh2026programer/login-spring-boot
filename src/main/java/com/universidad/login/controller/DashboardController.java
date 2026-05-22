package com.universidad.login.controller;

import com.universidad.login.model.Usuario;
import com.universidad.login.service.UsuarioService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {
    private final UsuarioService usuarioService;
    
    public DashboardController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    
    @GetMapping("/inicio")
    public String inicio(Authentication authentication, Model model) {
        String username = authentication.getName();
        Usuario usuario = usuarioService.buscarPorUsername(username).orElse(null);
        if (usuario != null) {
            usuarioService.actualizarUltimoAcceso(username);
        }
        model.addAttribute("usuario", usuario);
        return "dashboard/inicio";
    }
    
    @GetMapping("/admin-usuarios")
    public String adminUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "dashboard/admin-usuarios";
    }
}