package com.universidad.login.controller;

import com.universidad.login.model.RegistroDTO;
import com.universidad.login.model.Rol;
import com.universidad.login.model.Usuario;
import com.universidad.login.repository.RolRepository;
import com.universidad.login.service.UsuarioService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")  // Solo admins pueden entrar aquí
public class AdminController {

    private final UsuarioService usuarioService;
    private final RolRepository rolRepository;

    public AdminController(UsuarioService usuarioService, RolRepository rolRepository) {
        this.usuarioService = usuarioService;
        this.rolRepository = rolRepository;
    }

    // Listar todos los usuarios
    @GetMapping("/usuarios")
    public String listarUsuarios(Model model) {
        List<Usuario> usuarios = usuarioService.listarTodos();
        model.addAttribute("usuarios", usuarios);
        return "admin/usuarios";
    }

    // Mostrar formulario para crear nuevo usuario (con selección de rol)
    @GetMapping("/registro-admin")
    public String mostrarFormularioRegistroAdmin(Model model) {
        model.addAttribute("registroDTO", new RegistroDTO());
        List<Rol> roles = rolRepository.findAll();
        model.addAttribute("roles", roles);
        return "admin/registro-admin";
    }

    // Procesar el registro de un nuevo usuario (con rol asignado)
    @PostMapping("/registro-admin")
    public String registrarUsuarioPorAdmin(@ModelAttribute RegistroDTO registroDTO, Model model) {
        boolean exito = usuarioService.registrarUsuarioConRol(registroDTO);
        if (!exito) {
            model.addAttribute("error", "El nombre de usuario ya existe");
            model.addAttribute("roles", rolRepository.findAll());
            return "admin/registro-admin";
        }
        return "redirect:/admin/usuarios?creado";
    }
}