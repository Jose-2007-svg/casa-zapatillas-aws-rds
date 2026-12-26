package pe.com.casazapatillas.service;

import java.util.List;
import pe.com.casazapatillas.entity.EmpleadoEntity;

public interface EmpleadoService {
	List<EmpleadoEntity> findAll();
	List<EmpleadoEntity> findAllCustom();
	EmpleadoEntity findById(Long id);
	EmpleadoEntity add(EmpleadoEntity obj);
	EmpleadoEntity update(EmpleadoEntity obj, Long id);
	EmpleadoEntity delete(Long id);
	EmpleadoEntity enable(Long id);
}