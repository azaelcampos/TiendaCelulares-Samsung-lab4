package com.tiendacelularessamsunglab4.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.tiendacelularessamsunglab4.models.Categoria;
import com.tiendacelularessamsunglab4.services.ICategoriaService;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

	@Autowired
	private ICategoriaService categoriaService;

	// Método 1
	@GetMapping("/index")
	public String index(Model model) {
		model.addAttribute("categorias", categoriaService.buscarTodas());
		return "categorias/listCategoria";
	}

	// Método 2
	@GetMapping("/create")
	public String create(Categoria categoria) {
		return "categorias/formCategoria";
	}

	// Método 3
	@PostMapping("/save")
	public String save(Categoria categoria) {
		categoriaService.guardar(categoria);
		return "redirect:/categorias/index";
	}
	
	@GetMapping("/edit/{id}")
	public String edit(@PathVariable("id") Integer id, Model model) {
		Categoria categoria = categoriaService.buscarPorId(id);
		model.addAttribute("categoria", categoria);
		return "categorias/formCategoria";
	}

	@GetMapping("/delete/{id}")
	public String delete(@PathVariable("id") Integer id) {
		categoriaService.eliminar(id);
		return "redirect:/categorias/index";
	}

}
