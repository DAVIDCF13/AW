package pe.edu.upc.examenfinal.servicesinterfaces;

import org.springframework.stereotype.Service;
import pe.edu.upc.examenfinal.dtos.AlojamientoDTO;
import pe.edu.upc.examenfinal.entities.Alojamiento;
import pe.edu.upc.examenfinal.repositories.AlojamientoRepository;

import java.util.List;

@Service
public class AlojamientoService {

    private final AlojamientoRepository alojamientoRepository;

    public AlojamientoService(AlojamientoRepository alojamientoRepository) {
        this.alojamientoRepository = alojamientoRepository;
    }

    public List<Alojamiento> findAll() {
        return alojamientoRepository.findAll();
    }

    public Alojamiento create(AlojamientoDTO dto) {
        Alojamiento alojamiento = new Alojamiento();
        alojamiento.setNombre(dto.getNombre());
        alojamiento.setPrecio(dto.getPrecioPorNoche());
        return alojamientoRepository.save(alojamiento);
    }

    public Alojamiento update(Long id, AlojamientoDTO dto) {
        Alojamiento buscado = alojamientoRepository.findById(id).orElse(null);
        if (buscado != null) {
            buscado.setNombre(dto.getNombre());
            buscado.setPrecio(dto.getPrecioPorNoche());
            return alojamientoRepository.save(buscado);
        }
        return null;
    }
}