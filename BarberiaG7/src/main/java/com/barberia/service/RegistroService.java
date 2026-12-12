package com.barberia.service;

import com.barberia.domain.Usuario;
import jakarta.mail.MessagingException;
import java.util.Locale;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.mail.MailException;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

@Service
@RequiredArgsConstructor
public class RegistroService {

    private final CorreoService correoService;
    private final UsuarioService usuarioService;
    private final MessageSource messageSource;

    @Value("${servidor.http}")
    private String servidor;

    public Model activar(Model model, String correo, String clave) {
        Optional<Usuario> usuario = usuarioService.getUsuarioPorCorreoYClave(correo, clave);
        if (!usuario.isEmpty()) {
            model.addAttribute("usuario", usuario.get());
            model.addAttribute("clave", clave);
        } else {
            model.addAttribute("titulo", messageSource.getMessage("registro.activar", null, Locale.getDefault()));
            model.addAttribute("mensaje", messageSource.getMessage("registro.activar.error", null, Locale.getDefault()));
        }
        return model;
    }

    public void activar(Usuario usuario, String clave) {
        usuarioService.activarCliente(usuario, clave);
    }

    public Model crearUsuario(Model model, Usuario usuario) {
        String mensaje;
        try {
            String clave = demeClave();
            usuarioService.registrarCliente(usuario, clave);
            enviaCorreoActivar(usuario, clave);
            mensaje = String.format(messageSource.getMessage("registro.mensaje.activacion.ok", null, Locale.getDefault()), usuario.getCorreo());
        } catch (IllegalStateException | IllegalArgumentException e) {
            mensaje = messageSource.getMessage(e.getMessage(), null, Locale.getDefault());
        } catch (MessagingException | MailException e) {
            mensaje = String.format(messageSource.getMessage("registro.error04", null, Locale.getDefault()), usuario.getCorreo());
        }
        model.addAttribute("titulo", messageSource.getMessage("registro.activar", null, Locale.getDefault()));
        model.addAttribute("mensaje", mensaje);
        return model;
    }

    private String demeClave() {
        String tira = "ABCDEFGHIJKLMNOPQRSTUXYZabcdefghijklmnopqrstuvwxyz0123456789";
        String clave = "";
        for (int i = 0; i < 40; i++) {
            clave += tira.charAt((int) (Math.random() * tira.length()));
        }
        return clave;
    }

    private void enviaCorreoActivar(Usuario usuario, String clave) throws MessagingException {
        String mensaje = messageSource.getMessage("registro.correo.activar", null, Locale.getDefault());
        mensaje = String.format(mensaje, usuario.getNombre(), usuario.getApellidos(), servidor, usuario.getCorreo(), clave);
        String asunto = messageSource.getMessage("registro.mensaje.activacion", null, Locale.getDefault());
        correoService.enviarCorreoHtml(usuario.getCorreo(), asunto, mensaje);
    }
}
