package pe.com.casazapatillas.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import pe.com.casazapatillas.entity.ClienteEntity;
import pe.com.casazapatillas.entity.DistritoEntity;
import pe.com.casazapatillas.entity.SexoEntity;
import pe.com.casazapatillas.entity.TipoDocumentoEntity;
import pe.com.casazapatillas.service.ClienteService;
import pe.com.casazapatillas.service.DistritoService;
import pe.com.casazapatillas.service.SexoService;
import pe.com.casazapatillas.service.TipoDocumentoService;

@Controller
public class ClienteController {

	@Autowired
	private ClienteService servicio;

	@Autowired
	private DistritoService serviciodis;

	@Autowired
	private SexoService serviciosex;

	@Autowired
	private TipoDocumentoService serviciotd;

	@GetMapping("/cliente/listar")
	public String MostrarListarCliente(Model modelo) {
		modelo.addAttribute("listacliente", servicio.findAllCustom());
		return "cliente/listarcliente";
	}

	@GetMapping("/cliente/registro")
	public String MostrarRegistrarCliente() {
		return "cliente/registrarcliente";
	}

	@GetMapping("/cliente/actualiza/{id}")
	public String MostrarActualizarCliente(Model modelo, @PathVariable Long id) {
		modelo.addAttribute("cliente", servicio.findById(id));
		return "cliente/actualizarcliente";
	}

	@GetMapping("/cliente/habilita")
	public String MostrarHabilitarCliente(Model modelo) {
		modelo.addAttribute("listacliente", servicio.findAll());
		return "cliente/habilitarcliente";
	}

	@GetMapping("/cliente/eliminar/{id}")
	public String EliminarCliente(@PathVariable Long id) {
		servicio.delete(id);
		return "redirect:/cliente/listar";
	}

	@GetMapping("/cliente/habilitar/{id}")
	public String HabilitarCliente(@PathVariable Long id) {
		servicio.enable(id);
		return "redirect:/cliente/habilita";
	}

	@GetMapping("/cliente/deshabilitar/{id}")
	public String DeshabilitarCliente(@PathVariable Long id) {
		servicio.delete(id);
		return "redirect:/cliente/habilita";
	}

	@ModelAttribute("cliente")
	public ClienteEntity ModeloCliente() {
		return new ClienteEntity();
	}

	@ModelAttribute("listadistrito")
	public List<DistritoEntity> ModeloDistrito() {
		return serviciodis.findAllCustom();
	}

	@ModelAttribute("listasexo")
	public List<SexoEntity> ModeloSexo() {
		return serviciosex.findAllCustom();
	}

	@ModelAttribute("listatipodocumento")
	public List<TipoDocumentoEntity> ModeloTipoDocumento() {
		return serviciotd.findAllCustom();
	}

	@PostMapping("/cliente/registrar")
	public String RegistrarCliente(@ModelAttribute("cliente") ClienteEntity obj) {
		servicio.add(obj);
		return "redirect:/cliente/listar";
	}

	@PostMapping("/cliente/actualizar/{id}")
	public String ActualizarCliente(@ModelAttribute("cliente") ClienteEntity obj, @PathVariable Long id) {
		servicio.update(obj, id);
		return "redirect:/cliente/listar";
	}
}