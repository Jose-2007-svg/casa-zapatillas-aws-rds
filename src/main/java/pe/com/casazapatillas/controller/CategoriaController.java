package pe.com.casazapatillas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import pe.com.casazapatillas.entity.CategoriaEntity;
import pe.com.casazapatillas.service.CategoriaService;

@Controller
public class CategoriaController {

	@Autowired
	private CategoriaService servicio;

	@GetMapping("/categoria/listar")
	public String MostrarListarCategoria(Model modelo) {
		modelo.addAttribute("listacategoria", servicio.findAllCustom());
		return "categoria/listarcategoria";
	}

	@GetMapping("/categoria/registro")
	public String MostrarRegistrarCategoria() {
		return "categoria/registrarcategoria";
	}

	@GetMapping("/categoria/actualiza/{id}")
	public String MostrarActualizarCategoria(Model modelo, @PathVariable Long id) {
		modelo.addAttribute("listacategoria", servicio.findById(id));
		return "categoria/actualizarcategoria";
	}

	@GetMapping("/categoria/habilita")
	public String MostrarHabilitarCategoria(Model modelo) {
		modelo.addAttribute("listacategoria", servicio.findAll());
		return "categoria/habilitarcategoria";
	}

	@GetMapping("/categoria/eliminar/{id}")
	public String EliminarCategoria(@PathVariable Long id) {
		servicio.delete(id);
		return "redirect:/categoria/listar";
	}

	@GetMapping("/categoria/habilitar/{id}")
	public String HabilitarCategoria(@PathVariable Long id) {
		servicio.enable(id);
		return "redirect:/categoria/habilita";
	}

	@GetMapping("/categoria/deshabilitar/{id}")
	public String DeshabilitarCategoria(@PathVariable Long id) {
		servicio.delete(id);
		return "redirect:/categoria/habilita";
	}

	@ModelAttribute("categoria")
	public CategoriaEntity ModeloCategoria() {
		return new CategoriaEntity();
	}

	@PostMapping("/categoria/registrar")
	public String RegistrarCategoria(@ModelAttribute("categoria") CategoriaEntity obj) {
		servicio.add(obj);
		return "redirect:/categoria/listar";
	}

	@PostMapping("/categoria/actualizar/{id}")
	public String ActualizarCategoria(@ModelAttribute("categoria") CategoriaEntity obj, @PathVariable Long id) {
		servicio.update(obj, id);
		return "redirect:/categoria/listar";
	}
}