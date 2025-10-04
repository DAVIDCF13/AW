package pe.edu.upc.examenfinal.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upc.examenfinal.entities.Notificacion;

public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {
}
