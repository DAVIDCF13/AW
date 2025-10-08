package pe.edu.upc.examenfinal.servicesinterfaces;

import org.springframework.stereotype.Service;
import pe.edu.upc.examenfinal.dtos.ActividadDTO;
import pe.edu.upc.examenfinal.entities.Actividad;
import pe.edu.upc.examenfinal.repositories.ActividadRepository;
import pe.edu.upc.examenfinal.repositories.PaqueteActividadRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ActividadService {

    private final ActividadRepository actividadRepository;
    private final PaqueteActividadRepository paqueteActividadRepository;

    public ActividadService(ActividadRepository actividadRepository,
                            PaqueteActividadRepository paqueteActividadRepository) {
        this.actividadRepository = actividadRepository;
        this.paqueteActividadRepository = paqueteActividadRepository;
    }

    public List<ActividadDTO> findAll() {
        List<Actividad> actividades = actividadRepository.findAll();
        List<ActividadDTO> result = new ArrayList<>();
        for (Actividad a : actividades) {
            ActividadDTO dto = new ActividadDTO();
            dto.setId(a.getId());
            dto.setNombre(a.getNombre());
            dto.setDescripcion(a.getDescripcion());
            dto.setPrecio(a.getPrecio());
            dto.setPaqueteActividadId(a.getPaqueteActividad().getId());
            result.add(dto);
        }
        return result;
    }

    public ActividadDTO create(ActividadDTO dto) {
        Actividad a = new Actividad();
        a.setNombre(dto.getNombre());
        a.setDescripcion(dto.getDescripcion());
        a.setPrecio(dto.getPrecio());
        a.setPaqueteActividad(paqueteActividadRepository.findById(dto.getPaqueteActividadId())
                .orElseThrow(() -> new RuntimeException("PaqueteActividad no encontrado")));
        actividadRepository.save(a);
        dto.setId(a.getId());
        return dto;
    }

    public ActividadDTO update(Long id, ActividadDTO dto) {
        Actividad a = actividadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Actividad no encontrada"));
        a.setNombre(dto.getNombre());
        a.setDescripcion(dto.getDescripcion());
        a.setPrecio(dto.getPrecio());
        a.setPaqueteActividad(paqueteActividadRepository.findById(dto.getPaqueteActividadId())
                .orElseThrow(() -> new RuntimeException("PaqueteActividad no encontrado")));
        actividadRepository.save(a);
        dto.setId(a.getId());
        return dto;
    }
}
