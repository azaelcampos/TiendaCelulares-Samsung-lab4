package com.tiendacelularessamsunglab4.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.tiendacelularessamsunglab4.models.Telefono;
import com.tiendacelularessamsunglab4.services.ICategoriaService;
import com.tiendacelularessamsunglab4.services.ITelefonoService;

@Controller
@RequestMapping("/telefonos")
public class TelefonoController {

	@Autowired
	private ITelefonoService telefonoService;

	// Inyectamos también las categorías
	@Autowired
	private ICategoriaService categoriaService;

	// Mostrar la tabla de teléfonos (Vista de Administrador)
	@GetMapping("/index")
	public String index(Model model) {
		model.addAttribute("telefonos", telefonoService.buscarTodos());
		return "telefonos/listTelefono";
	}

	// Mostrar el formulario para agregar un nuevo teléfono
	@GetMapping("/create")
	public String create(Telefono telefono, Model model) {
		// Pasamos la lista de categorías a la vista para armar el menú desplegable (Select)
		model.addAttribute("categorias", categoriaService.buscarTodas());
		return "telefonos/formTelefono";
	}

	// Guardar el teléfono en la base de datos
	@PostMapping("/save")
	public String save(Telefono telefono) {
		telefonoService.guardar(telefono);
		return "redirect:/telefonos/index";
	}
	
	@GetMapping("/edit/{id}")
	public String edit(@PathVariable("id") Integer id, Model model) {
		Telefono telefono = telefonoService.buscarPorId(id);
		model.addAttribute("telefono", telefono);
		model.addAttribute("categorias", categoriaService.buscarTodas());
		return "telefonos/formTelefono"; // Reutiliza el mismo formulario de creación
	}
	
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable("id") Integer id) {
		telefonoService.eliminar(id);
		return "redirect:/telefonos/index";
	}
	
}