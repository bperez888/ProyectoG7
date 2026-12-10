package com.barberia.service;

import com.barberia.domain.Usuario;
import com.barberia.repository.RolRepository;
import com.barberia.repository.UsuarioRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    public static final String ROL_CLIENTE = "Cliente";

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public Usuario registrarCliente(Usuario usuario, String clave) {
        if (usuario.getCorreo() == null || usuario.getCorreo().isBlank()
                || usuario.getNombre() == null || usuario.getNombre().isBlank()
                || usuario.getApellidos() == null || usuario.getApellidos().isBlank()) {
            throw new IllegalArgumentException("registro.error03");
        }
        usuario.setCorreo(usuario.getCorreo().trim().toLowerCase());
        var existente = usuarioRepository.findByCorreo(usuario.getCorreo());
        if (existente.isPresent() && existente.get().isActivo()) {
            throw new IllegalStateException("registro.error01");
        }
        var rolOptional = rolRepository.findByNombre(ROL_CLIENTE);
        if (rolOptional.isEmpty()) {
            throw new IllegalArgumentException("registro.error02");
        }
        if (existente.isPresent()) {
            usuario.setIdUsuario(existente.get().getIdUsuario());
        } else {
            usuario.setIdUsuario(null);
        }
        usuario.setRol(rolOptional.get());
        usuario.setActivo(false);
        usuario.setContrasena(clave);
        return usuarioRepository.save(usuario);
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> getUsuarioPorCorreoYClave(String correo, String clave) {
        return usuarioRepository.findByCorreoAndContrasenaAndActivoFalse(correo, clave);
    }

    @Transactional
    public void activarCliente(Usuario datos, String clave) {
        var usuarioOptional = usuarioRepository.findByCorreoAndContrasenaAndActivoFalse(datos.getCorreo(), clave);
        if (usuarioOptional.isEmpty()) {
            throw new IllegalArgumentException("registro.activar.error");
        }
        if (datos.getContrasena() == null || datos.getContrasena().isBlank()
                || datos.getNombre() == null || datos.getNombre().isBlank()
                || datos.getApellidos() == null || datos.getApellidos().isBlank()) {
            throw new IllegalArgumentException("registro.error03");
        }
        Usuario usuario = usuarioOptional.get();
        usuario.setNombre(datos.getNombre());
        usuario.setApellidos(datos.getApellidos());
        usuario.setTelefono(datos.getTelefono());
        usuario.setContrasena(passwordEncoder.encode(datos.getContrasena()));
        usuario.setActivo(true);
        usuarioRepository.save(usuario);
    }

    @Transactional(readOnly = true)
    public List<Usuario> getClientes() {
        return usuarioRepository.findByRolNombreOrderByApellidosAscNombreAsc(ROL_CLIENTE);
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> getUsuarioPorCorreo(String correo) {
        if (correo == null || correo.isBlank()) {
            return Optional.empty();
        }
        return usuarioRepository.findByCorreo(correo.trim().toLowerCase());
    }

    @Transactional
    public void actualizarPerfil(String correo, Usuario datos) {
        var usuarioOptional = usuarioRepository.findByCorreo(correo);
        if (usuarioOptional.isEmpty()) {
            throw new IllegalArgumentException("perfil.error01");
        }
        Usuario usuario = usuarioOptional.get();
        usuario.setNombre(datos.getNombre());
        usuario.setApellidos(datos.getApellidos());
        usuario.setTelefono(datos.getTelefono());
        if (datos.getContrasena() != null && !datos.getContrasena().isBlank()) {
            usuario.setContrasena(passwordEncoder.encode(datos.getContrasena()));
        }
        usuarioRepository.save(usuario);
    }
}
