package com.barberia.controller;

import com.barberia.domain.Usuario;
import com.barberia.service.RegistroService;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/registro")
public class RegistroController {

    private final RegistroService registroService;
    private final MessageSource messageSource;

    @PostMapping("/crearUsuario")
    public String crearUsuario(Model model, Usuario usuario) {
        model = registroService.crearUsuario(model, usuario);
        return "registro/salida";
    }

    @GetMapping("/activacion/{correo}/{clave}")
    public String activar(
            Model model,
            @PathVariable(value = "correo") String correo,
            @PathVariable(value = "clave") String clave) {
        model = registroService.activar(model, correo, clave);
        if (model.containsAttribute("usuario")) {
            return "registro/activa";
        } else {
            return "registro/salida";
        }
    }

    @PostMapping("/activar")
    public String activar(Model model, Usuario usuario,
            @RequestParam("clave") String clave,
            RedirectAttributes redirectAttributes) {
        try {
            registroService.activar(usuario, clave);
        } catch (IllegalArgumentException e) {
            model.addAttribute("titulo", messageSource.getMessage("registro.activar", null, Locale.getDefault()));
            model.addAttribute("mensaje", messageSource.getMessage(e.getMessage(), null, Locale.getDefault()));
            return "registro/salida";
        }
        redirectAttributes.addFlashAttribute("todoOk", messageSource.getMessage("registro.ok", null, Locale.getDefault()));
        return "redirect:/login";
    }
}
