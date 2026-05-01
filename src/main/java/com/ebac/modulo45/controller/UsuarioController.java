package com.ebac.modulo45.controller;

import com.ebac.modulo45.dto.ResponseWrapper;
import com.ebac.modulo45.dto.Telefono;
import com.ebac.modulo45.dto.Usuario;
import com.ebac.modulo45.feign.FeignUserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Slf4j
@RestController
public class UsuarioController {

    @Autowired
    FeignUserService feignUserService;

    @RequestMapping(value = "/usuario", method = RequestMethod.GET)
    public Object informacionUsuario(HttpServletRequest request, HttpServletResponse response, Model model) {
        String idUsuario = request.getParameter("idUsuario");
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("usuario");
        Usuario usuario = Usuario.creaUsuarioVacio();

        if (!Objects.isNull(idUsuario) && !idUsuario.isEmpty()) {
            ResponseWrapper<Usuario> usuarioResponse = feignUserService.getUserById(Integer.parseInt(idUsuario));
            if (usuarioResponse.isSuccess()) {
                usuario = usuarioResponse.getResponseEntity().getBody();
            }
        }

        model.addAttribute("usuario", usuario);
        return modelAndView;
    }

    @RequestMapping(value = "/formulario-usuario", method = RequestMethod.GET)
    public Object formularioUsuario(HttpServletRequest request, HttpServletResponse response, Model model) {
        String idUsuario = request.getParameter("idUsuario");
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("formulario-usuario");

        Usuario usuario = Usuario.creaUsuarioVacio();
        List<Telefono> telefonos = new ArrayList<>(usuario.getTelefonos());
        Telefono telefono = telefonos.get(0);
        model.addAttribute("propositoFormulario", "Crear usuario");

        if (!Objects.isNull(idUsuario) && !idUsuario.isEmpty()) {
            ResponseWrapper<Usuario> usuarioResponse = feignUserService.getUserById(Integer.parseInt(idUsuario));
            if (usuarioResponse.isSuccess()) {
                usuario = usuarioResponse.getResponseEntity().getBody();

                // Actividad: Retornamos TODOS los teléfonos en caso de tener más de 1
                if (usuario.getTelefonos() != null && usuario.getTelefonos().size() > 0) {
                    telefonos = new ArrayList<>(usuario.getTelefonos());
                    telefono = telefonos.get(0); // primer teléfono para el formulario
                }
                model.addAttribute("propositoFormulario", "Actualizar usuario");
            }
        }

        model.addAttribute("usuario", usuario);
        model.addAttribute("telefono", telefono);   // primer teléfono (para el formulario)
        model.addAttribute("telefonos", telefonos); // lista completa (actividad 4)
        return modelAndView;
    }

    @RequestMapping(value = "/guardar-usuario", method = RequestMethod.POST)
    public ResponseEntity<Response> saveUserConfiguration(HttpServletRequest request) {
        log.info("Guardando información de usuario {}", request.getParameter("FormUsuarioNombre"));
        HttpStatus statusCode = HttpStatus.OK;
        Response response = null;

        try {
            String usuarioId = request.getParameter("FormUsuarioId");
            String usuarioNombre = request.getParameter("FormUsuarioNombre");
            String usuarioEdad = request.getParameter("FormUsuarioEdad");
            String telefonoTipo = request.getParameter("FormTelefonoTipo");
            String telefonoLada = request.getParameter("FormTelefonoLada");
            String telefonoNumero = request.getParameter("FormTelefonoNumero");

            // Validar información recibida
            if (usuarioId == null || usuarioId.isEmpty()) {
                throw new IllegalArgumentException("El ID de usuario es requerido");
            }
            if (usuarioNombre == null || usuarioNombre.trim().isEmpty()) {
                throw new IllegalArgumentException("El nombre del usuario es requerido");
            }
            if (usuarioEdad == null || usuarioEdad.trim().isEmpty()) {
                throw new IllegalArgumentException("La edad del usuario es requerida");
            }
            if (!usuarioEdad.matches("\\d+")) {
                throw new IllegalArgumentException("La edad debe ser un número válido");
            }
            if (Integer.parseInt(usuarioEdad) <= 0 || Integer.parseInt(usuarioEdad) > 120) {
                throw new IllegalArgumentException("La edad debe estar entre 1 y 120");
            }
            if (telefonoTipo == null || telefonoTipo.trim().isEmpty()) {
                throw new IllegalArgumentException("El tipo de teléfono es requerido");
            }
            if (telefonoLada == null || telefonoLada.trim().isEmpty()) {
                throw new IllegalArgumentException("La lada del teléfono es requerida");
            }
            if (!telefonoLada.matches("\\d+")) {
                throw new IllegalArgumentException("La lada debe ser un número válido");
            }
            if (telefonoNumero == null || telefonoNumero.trim().isEmpty()) {
                throw new IllegalArgumentException("El número de teléfono es requerido");
            }

            // Si el usuarioId tiene información se trata de una actualización
            Usuario.UsuarioBuilder usuarioBuilder = Usuario.builder();
            if (!usuarioId.equals("0")) {
                usuarioBuilder = usuarioBuilder.idUsuario(Integer.parseInt(usuarioId));
            }

            // Generamos el teléfono recibido
            Telefono telefono = Telefono.builder()
                    .tipoTelefono(telefonoTipo)
                    .lada(Integer.parseInt(telefonoLada))
                    .numero(telefonoNumero)
                    .build();

            // Generamos el usuario
            Usuario usuario = usuarioBuilder
                    .nombre(usuarioNombre)
                    .edad(Integer.parseInt(usuarioEdad))
                    .telefonos(List.of(telefono))
                    .build();

            ResponseWrapper<Usuario> user = feignUserService.createUser(usuario);
            if (!user.isSuccess()) {
                ErrorResponse errorResponse = new ErrorResponse();
                errorResponse.addMessage(user.getMessage());
                response = errorResponse;
                statusCode = HttpStatus.resolve(user.getResponseEntity().getStatusCodeValue());
            }

        } catch (IllegalArgumentException e) {
            log.warn("Error de validación: {}", e.getMessage());
            ErrorResponse errorResponse = new ErrorResponse();
            errorResponse.addMessage(e.getMessage());
            response = errorResponse;
            statusCode = HttpStatus.BAD_REQUEST;
        } catch (Exception e) {
            log.error("Error inesperado: {}", e.getMessage());
            statusCode = HttpStatus.BAD_REQUEST;
        }

        return new ResponseEntity<>(response, statusCode);
    }
}