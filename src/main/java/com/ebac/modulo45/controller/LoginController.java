package com.ebac.modulo45.controller;

import com.ebac.modulo45.repository.UsuarioLoginRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;

@Slf4j
@RestController
public class LoginController {

    @Autowired
    private UsuarioLoginRepository usuarioLoginRepository;

    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public Object login(HttpServletRequest request, HttpServletResponse response, Model model) throws IOException {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("pagina-login");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Validamos que username y password no sean nulos o vacíos
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            log.warn("Usuario o contraseña vacíos");
            modelAndView.addObject("error", "Usuario y contraseña son requeridos");
            return modelAndView;
        }

        // Validamos el usuario contra la base de datos
        boolean usuarioValido = usuarioLoginRepository
                .findByUsernameAndPassword(username, password)
                .isPresent();

        if (usuarioValido) {
            log.info("Login exitoso para usuario: {}", username);
            request.getSession().setAttribute("username", username);
            response.sendRedirect("/");
        } else {
            log.warn("Login fallido para usuario: {}", username);
            modelAndView.addObject("error", "Usuario o contraseña incorrectos");
        }

        return modelAndView;
    }

    @RequestMapping(value = "/logout", method = RequestMethod.GET)
    public Object logout(HttpServletRequest request, HttpServletResponse response) {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("pagina-login");

        request.getSession().setAttribute("username", null);

        return modelAndView;
    }
}
