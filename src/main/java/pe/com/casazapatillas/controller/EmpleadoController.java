package pe.com.casazapatillas.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import pe.com.casazapatillas.entity.DistritoEntity;
import pe.com.casazapatillas.entity.EmpleadoEntity;
import pe.com.casazapatillas.entity.EstadoCivilEntity;
import pe.com.casazapatillas.entity.RolEntity;
import pe.com.casazapatillas.entity.SexoEntity;
import pe.com.casazapatillas.entity.TipoDocumentoEntity;
import pe.com.casazapatillas.service.DistritoService;
import pe.com.casazapatillas.service.EmpleadoService;
import pe.com.casazapatillas.service.EstadoCivilService;
import pe.com.casazapatillas.service.RolService;
import pe.com.casazapatillas.service.SexoService;
import pe.com.casazapatillas.service.TipoDocumentoService;

@Controller
public class EmpleadoController {

	@Autowired
	private EmpleadoService servicio;

	@Autowired
	private DistritoService servicioDistrito;

	@Autowired
	private RolService servicioRol;

	@Autowired
	private SexoService servicioSexo;

	@Autowired
	private TipoDocumentoService servicioTipoDocumento;

	@Autowired
	private EstadoCivilService servicioEstadoCivil;

	@GetMapping("/empleado/listar")
	public String MostrarListarEmpleado(Model modelo) {
		modelo.addAttribute("listaempleado", servicio.findAllCustom());
		return "empleado/listarempleado";
	}

	@GetMapping("/empleado/registro")
	public String MostrarRegistrarEmpleado() {
		return "empleado/registrarempleado";
	}

	@GetMapping("/empleado/actualiza/{id}")
	public String MostrarActualizarEmpleado(Model modelo, @PathVariable Long id) {
		modelo.addAttribute("empleado", servicio.findById(id));
		return "empleado/actualizarempleado";
	}

	@GetMapping("/empleado/habilita")
	public String MostrarHabilitarEmpleado(Model modelo) {
		modelo.addAttribute("listaempleado", servicio.findAll());
		return "empleado/habilitarempleado";
	}

	@GetMapping("/empleado/eliminar/{id}")
	public String EliminarEmpleado(@PathVariable Long id) {
		servicio.delete(id);
		return "redirect:/empleado/listar";
	}

	@GetMapping("/empleado/habilitar/{id}")
	public String HabilitarEmpleado(@PathVariable Long id) {
		servicio.enable(id);
		return "redirect:/empleado/habilita";
	}

	@GetMapping("/empleado/deshabilitar/{id}")
	public String DeshabilitarEmpleado(@PathVariable Long id) {
		servicio.delete(id);
		return "redirect:/empleado/habilita";
	}

	@ModelAttribute("empleado")
	public EmpleadoEntity ModeloEmpleado() {
		return new EmpleadoEntity();
	}

	@ModelAttribute("listadistrito")
	public List<DistritoEntity> ModeloDistrito() {
		return servicioDistrito.findAllCustom();
	}

	@ModelAttribute("listarol")
	public List<RolEntity> ModeloRol() {
		return servicioRol.findAllCustom();
	}

	@ModelAttribute("listasexo")
	public List<SexoEntity> ModeloSexo() {
		return servicioSexo.findAllCustom();
	}

	@ModelAttribute("listatipodocumento")
	public List<TipoDocumentoEntity> ModeloTipoDocumento() {
		return servicioTipoDocumento.findAllCustom();
	}

	@ModelAttribute("listaestadocivil")
	public List<EstadoCivilEntity> ModeloEstadoCivil() {
		return servicioEstadoCivil.findAllCustom();
	}

	@PostMapping("/empleado/registrar")
	public String RegistrarEmpleado(@ModelAttribute("empleado") EmpleadoEntity obj) {
		servicio.add(obj);
		return "redirect:/empleado/listar";
	}

	@PostMapping("/empleado/actualizar/{id}")
	public String ActualizarEmpleado(@ModelAttribute("empleado") EmpleadoEntity obj, @PathVariable Long id) {
		servicio.update(obj, id);
		return "redirect:/empleado/listar";
	}
}