package com.universidad.login.service;

import com.universidad.login.model.RegistroDTO;
import com.universidad.login.model.Rol;
import com.universidad.login.model.Usuario;
import com.universidad.login.repository.RolRepository;
import com.universidad.login.repository.UsuarioRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;
    
    public UsuarioService(UsuarioRepository usuarioRepository, RolRepository rolRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    // Crea el administrador automáticamente si no existe (solo la primera vez)
    @PostConstruct
    public void crearAdminInicial() {
        if (usuarioRepository.findByUsername("admin").isEmpty()) {
            Usuario admin = new Usuario();
            admin.setNombre("Administrador");
            admin.setApellido("Sistema");
            admin.setEmail("admin@universidad.edu.co");
            admin.setUsername("admin");
            // Contraseña en texto plano, el encoder la hashea automáticamente
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setActivo(true);
            
            Rol rolAdmin = rolRepository.findByNombre("ROLE_ADMIN")
                .orElseThrow(() -> new RuntimeException("Rol ROLE_ADMIN no existe. Ejecuta el script de roles."));
            admin.setRoles(Set.of(rolAdmin));
            
            usuarioRepository.save(admin);
            System.out.println("✅ Administrador creado: usuario 'admin' con contraseña 'admin'");
        } else {
            System.out.println("ℹ️ El administrador ya existe. No se crea nuevamente.");
        }
    }
    
    public boolean registrarUsuario(RegistroDTO registroDTO) {
        if (usuarioRepository.findByUsername(registroDTO.getUsername()).isPresent()) {
            return false;
        }
        Usuario usuario = new Usuario();
        usuario.setNombre(registroDTO.getNombre());
        usuario.setApellido(registroDTO.getApellido());
        usuario.setEmail(registroDTO.getEmail());
        usuario.setUsername(registroDTO.getUsername());
        usuario.setPassword(passwordEncoder.encode(registroDTO.getPassword()));
        usuario.setActivo(true);
        
        Rol rolUser = rolRepository.findByNombre("ROLE_USER")
            .orElseThrow(() -> new RuntimeException("Rol ROLE_USER no encontrado"));
        usuario.setRoles(Set.of(rolUser));
        
        usuarioRepository.save(usuario);
        return true;
    }
    
    public boolean registrarUsuarioConRol(RegistroDTO registroDTO) {
        if (usuarioRepository.findByUsername(registroDTO.getUsername()).isPresent()) {
            return false;
        }
        Usuario usuario = new Usuario();
        usuario.setNombre(registroDTO.getNombre());
        usuario.setApellido(registroDTO.getApellido());
        usuario.setEmail(registroDTO.getEmail());
        usuario.setUsername(registroDTO.getUsername());
        usuario.setPassword(passwordEncoder.encode(registroDTO.getPassword()));
        usuario.setActivo(true);
        
        String rolNombre = (registroDTO.getRolNombre() == null || registroDTO.getRolNombre().isEmpty())
                            ? "ROLE_USER"
                            : registroDTO.getRolNombre();
        
        Rol rol = rolRepository.findByNombre(rolNombre)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado: " + rolNombre));
        usuario.setRoles(Set.of(rol));
        
        usuarioRepository.save(usuario);
        return true;
    }
    
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
    
    public Optional<Usuario> buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }
    
    public void actualizarUltimoAcceso(String username) {
        usuarioRepository.findByUsername(username).ifPresent(u -> {
            u.setUltimoAcceso(java.time.LocalDateTime.now());
            usuarioRepository.save(u);
        });
    }
}