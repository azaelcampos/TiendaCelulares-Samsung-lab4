package com.tiendacelularessamsunglab4.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tiendacelularessamsunglab4.services.ITelefonoService;

@Controller
public class HomeController {

    @Autowired
    private ITelefonoService telefonoService;

    @GetMapping("/")
    public String mostrarHome(Model model) {
        // Obtenemos los teléfonos y los pasamos a la vista
        model.addAttribute("telefonos", telefonoService.buscarTodos());
        return "home";
    }
    
    @GetMapping("/detalle/{id}")
    public String verDetalle(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("telefono", telefonoService.buscarPorId(id));
        return "detalle"; // Apunta a una nueva vista llamada detalle.html
    }
    
}