package pe.edu.upc.examenfinal.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upc.examenfinal.entities.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}
