package pe.com.casazapatillas.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.com.casazapatillas.entity.EstadoCivilEntity;

public interface EstadoCivilRepository extends JpaRepository<EstadoCivilEntity, Long> {
	@Query("select e from EstadoCivilEntity e where e.estado=true")
	List<EstadoCivilEntity> findAllCustom();
}