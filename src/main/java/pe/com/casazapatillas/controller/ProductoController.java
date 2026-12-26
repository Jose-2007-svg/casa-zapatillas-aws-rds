package pe.com.casazapatillas.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import pe.com.casazapatillas.entity.CategoriaEntity;
import pe.com.casazapatillas.entity.ColorEntity;
import pe.com.casazapatillas.entity.MarcaEntity;
import pe.com.casazapatillas.entity.ProductoEntity;
import pe.com.casazapatillas.service.CategoriaService;
import pe.com.casazapatillas.service.ColorService;
import pe.com.casazapatillas.service.MarcaService;
import pe.com.casazapatillas.service.ProductoService;

@Controller
public class ProductoController {

	@Autowired
	private ProductoService servicio;

	@Autowired
	private MarcaService servicioMarca;

	@Autowired
	private CategoriaService servicioCategoria;

	@Autowired
	private ColorService servicioColor;

	@GetMapping("/producto/listar")
	public String MostrarListarProducto(Model modelo) {
		modelo.addAttribute("listaproducto", servicio.findAllCustom());
		return "producto/listarproducto";
	}

	@GetMapping("/producto/registro")
	public String MostrarRegistrarProducto() {
		return "producto/registrarproducto";
	}

	@GetMapping("/producto/actualiza/{id}")
	public String MostrarActualizarProducto(Model modelo, @PathVariable Long id) {
		modelo.addAttribute("producto", servicio.findById(id));
		return "producto/actualizarproducto";
	}

	@GetMapping("/producto/habilita")
	public String MostrarHabilitarProducto(Model modelo) {
		modelo.addAttribute("listaproducto", servicio.findAll());
		return "producto/habilitarproducto";
	}

	@GetMapping("/producto/eliminar/{id}")
	public String EliminarProducto(@PathVariable Long id) {
		servicio.delete(id);
		return "redirect:/producto/listar";
	}

	@GetMapping("/producto/habilitar/{id}")
	public String HabilitarProducto(@PathVariable Long id) {
		servicio.enable(id);
		return "redirect:/producto/habilita";
	}

	@GetMapping("/producto/deshabilitar/{id}")
	public String DeshabilitarProducto(@PathVariable Long id) {
		servicio.delete(id);
		return "redirect:/producto/habilita";
	}

	@ModelAttribute("producto")
	public ProductoEntity ModeloProducto() {
		return new ProductoEntity();
	}

	@ModelAttribute("listamarca")
	public List<MarcaEntity> ModeloMarca() {
		return servicioMarca.findAllCustom();
	}

	@ModelAttribute("listacategoria")
	public List<CategoriaEntity> ModeloCategoria() {
		return servicioCategoria.findAllCustom();
	}

	@ModelAttribute("listacolor")
	public List<ColorEntity> ModeloColor() {
		return servicioColor.findAllCustom();
	}

	@PostMapping("/producto/registrar")
	public String RegistrarProducto(@ModelAttribute("producto") ProductoEntity obj) {
		servicio.add(obj);
		return "redirect:/producto/listar";
	}

	@PostMapping("/producto/actualizar/{id}")
	public String ActualizarProducto(@ModelAttribute("producto") ProductoEntity obj, @PathVariable Long id) {
		servicio.update(obj, id);
		return "redirect:/producto/listar";
	}
}