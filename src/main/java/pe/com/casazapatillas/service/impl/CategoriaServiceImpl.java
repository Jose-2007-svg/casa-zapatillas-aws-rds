package pe.com.casazapatillas.service.impl;

import java.util.List;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.entity.CategoriaEntity;
import pe.com.casazapatillas.repository.CategoriaRepository;
import pe.com.casazapatillas.service.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService {

	@Autowired
	private CategoriaRepository repositorio;

	@Override
	public List<CategoriaEntity> findAll() {
		return repositorio.findAll();
	}

	@Override
	public List<CategoriaEntity> findAllCustom() {
		return repositorio.findAllCustom();
	}

	@Override
	public CategoriaEntity findById(Long id) {
		return repositorio.findById(id).get();
	}

	@Override
	public CategoriaEntity add(CategoriaEntity obj) {
		return repositorio.save(obj);
	}

	@Override
	public CategoriaEntity update(CategoriaEntity obj, Long id) {
		CategoriaEntity objcat = repositorio.findById(id).get();
		BeanUtils.copyProperties(obj, objcat);
		return repositorio.save(objcat);
	}

	@Override
	public CategoriaEntity delete(Long id) {
		CategoriaEntity objcat = repositorio.findById(id).get();
		objcat.setEstado(false);
		return repositorio.save(objcat);
	}

	@Override
	public CategoriaEntity enable(Long id) {
		CategoriaEntity objcat = repositorio.findById(id).get();
		objcat.setEstado(true);
		return repositorio.save(objcat);
	}
}