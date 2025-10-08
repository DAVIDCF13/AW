package pe.edu.upc.examenfinal.servicesinterfaces;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import pe.edu.upc.examenfinal.dtos.PuntosFidelidadDTO;
import pe.edu.upc.examenfinal.entities.PuntosFidelidad;
import pe.edu.upc.examenfinal.repositories.PuntosFidelidadRepository;

import java.util.List;

@Service
public class PuntosFidelidadService {

    private final PuntosFidelidadRepository puntosFidelidadRepository;

    public PuntosFidelidadService(PuntosFidelidadRepository puntosFidelidadRepository) {
        this.puntosFidelidadRepository = puntosFidelidadRepository;
    }

    public List<PuntosFidelidad> findAll() {
        return puntosFidelidadRepository.findAll();
    }

    public PuntosFidelidad create(PuntosFidelidad puntos) {
        return puntosFidelidadRepository.save(puntos);
    }

    public PuntosFidelidad update(Long id, PuntosFidelidad puntos) {
        PuntosFidelidad buscado = puntosFidelidadRepository.findById(id).orElse(null);
        if (buscado != null) {
            new ModelMapper().map(puntos, buscado);
            return puntosFidelidadRepository.save(buscado);
        }
        return null;
    }

    public List<PuntosFidelidadDTO> findAllDTO() {
        ModelMapper mapper = new ModelMapper();
        return findAll().stream()
                .map(p -> {
                    PuntosFidelidadDTO dto = new PuntosFidelidadDTO();
                    dto.setId(p.getId());
                    dto.setUsuarioId(p.getUsuario().getId());
                    dto.setPuntosAcumulados(p.getPuntosAcumulados());
                    return dto;
                })
                .toList();
    }
}