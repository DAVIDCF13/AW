package pe.edu.upc.examenfinal.servicesinterfaces;

import org.springframework.stereotype.Service;
import pe.edu.upc.examenfinal.dtos.HistorialPuntosDTO;
import pe.edu.upc.examenfinal.entities.HistorialPuntos;
import pe.edu.upc.examenfinal.entities.Usuario;
import pe.edu.upc.examenfinal.repositories.HistorialPuntosRepository;
import pe.edu.upc.examenfinal.repositories.UsuarioRepository;

import java.util.List;

@Service
public class HistorialPuntosService {

    private final HistorialPuntosRepository historialPuntosRepository;
    private final UsuarioRepository usuarioRepository;

    public HistorialPuntosService(HistorialPuntosRepository historialPuntosRepository,
                                  UsuarioRepository usuarioRepository) {
        this.historialPuntosRepository = historialPuntosRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<HistorialPuntosDTO> findAllDTO() {
        return historialPuntosRepository.findAll().stream().map(h ->
                new HistorialPuntosDTO(
                        h.getId(),
                        h.getUsuario().getId(),
                        h.getPuntos(),
                        h.getFecha()
                )
        ).toList();
    }

    public HistorialPuntosDTO create(HistorialPuntosDTO dto) {
        HistorialPuntos h = new HistorialPuntos();
        h.setPuntos(dto.getPuntos());
        h.setFecha(dto.getFecha());

        Usuario u = usuarioRepository.findById(dto.getUsuarioId()).orElse(null);
        h.setUsuario(u);

        HistorialPuntos saved = historialPuntosRepository.save(h);
        return new HistorialPuntosDTO(
                saved.getId(),
                saved.getUsuario().getId(),
                saved.getPuntos(),
                saved.getFecha()
        );
    }

    public HistorialPuntosDTO update(Long id, HistorialPuntosDTO dto) {
        HistorialPuntos h = historialPuntosRepository.findById(id).orElse(null);
        if (h != null) {
            h.setPuntos(dto.getPuntos());
            h.setFecha(dto.getFecha());

            Usuario u = usuarioRepository.findById(dto.getUsuarioId()).orElse(null);
            h.setUsuario(u);

            HistorialPuntos saved = historialPuntosRepository.save(h);
            return new HistorialPuntosDTO(
                    saved.getId(),
                    saved.getUsuario().getId(),
                    saved.getPuntos(),
                    saved.getFecha()
            );
        }
        return null;
    }
}