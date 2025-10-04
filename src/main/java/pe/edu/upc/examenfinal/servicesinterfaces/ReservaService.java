package pe.edu.upc.examenfinal.servicesinterfaces;

import org.springframework.stereotype.Service;
import pe.edu.upc.examenfinal.dtos.ReservaDTO;
import pe.edu.upc.examenfinal.entities.Reserva;
import pe.edu.upc.examenfinal.repositories.AlojamientoRepository;
import pe.edu.upc.examenfinal.repositories.PaqueteTuristicoRepository;
import pe.edu.upc.examenfinal.repositories.ReservaRepository;
import pe.edu.upc.examenfinal.repositories.TransporteRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final AlojamientoRepository alojamientoRepository;
    private final PaqueteTuristicoRepository paqueteRepository;
    private final TransporteRepository transporteRepository;

    public ReservaService(ReservaRepository reservaRepository,
                          AlojamientoRepository alojamientoRepository,
                          PaqueteTuristicoRepository paqueteRepository,
                          TransporteRepository transporteRepository) {
        this.reservaRepository = reservaRepository;
        this.alojamientoRepository = alojamientoRepository;
        this.paqueteRepository = paqueteRepository;
        this.transporteRepository = transporteRepository;
    }

    public List<ReservaDTO> findAll() {
        List<Reserva> reservas = reservaRepository.findAll();
        List<ReservaDTO> result = new ArrayList<>();
        for (Reserva r : reservas) {
            ReservaDTO dto = new ReservaDTO();
            dto.setId(r.getId());
            dto.setAlojamientoId(r.getAlojamiento().getId());
            dto.setPaqueteTuristicoId(r.getPaqueteTuristico().getId());
            dto.setTransporteId(r.getTransporte() != null ? r.getTransporte().getId() : null);
            dto.setFecha(r.getFecha());
            dto.setCantidadPersonas(r.getCantidadPersonas());
            result.add(dto);
        }
        return result;
    }

    public ReservaDTO create(ReservaDTO dto) {
        Reserva r = new Reserva();
        r.setFecha(dto.getFecha());
        r.setCantidadPersonas(dto.getCantidadPersonas());
        r.setAlojamiento(alojamientoRepository.findById(dto.getAlojamientoId())
                .orElseThrow(() -> new RuntimeException("Alojamiento no encontrado")));
        r.setPaqueteTuristico(paqueteRepository.findById(dto.getPaqueteTuristicoId())
                .orElseThrow(() -> new RuntimeException("Paquete turístico no encontrado")));
        if (dto.getTransporteId() != null) {
            r.setTransporte(transporteRepository.findById(dto.getTransporteId())
                    .orElseThrow(() -> new RuntimeException("Transporte no encontrado")));
        }

        reservaRepository.save(r);
        dto.setId(r.getId());
        return dto;
    }

    public ReservaDTO update(Long id, ReservaDTO dto) {
        Reserva r = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
        r.setFecha(dto.getFecha());
        r.setCantidadPersonas(dto.getCantidadPersonas());

        r.setAlojamiento(alojamientoRepository.findById(dto.getAlojamientoId())
                .orElseThrow(() -> new RuntimeException("Alojamiento no encontrado")));
        r.setPaqueteTuristico(paqueteRepository.findById(dto.getPaqueteTuristicoId())
                .orElseThrow(() -> new RuntimeException("Paquete turístico no encontrado")));
        if (dto.getTransporteId() != null) {
            r.setTransporte(transporteRepository.findById(dto.getTransporteId())
                    .orElseThrow(() -> new RuntimeException("Transporte no encontrado")));
        } else {
            r.setTransporte(null);
        }

        reservaRepository.save(r);
        dto.setId(r.getId());
        return dto;
    }
}