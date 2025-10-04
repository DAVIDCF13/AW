package pe.edu.upc.examenfinal.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upc.examenfinal.entities.Actividad;

public interface ActividadRepository extends JpaRepository<Actividad, Long> {
}
