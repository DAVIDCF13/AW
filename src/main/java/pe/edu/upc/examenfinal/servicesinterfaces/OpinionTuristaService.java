package pe.edu.upc.examenfinal.servicesinterfaces;

import org.springframework.stereotype.Service;
import pe.edu.upc.examenfinal.dtos.OpinionTuristaDTO;
import pe.edu.upc.examenfinal.entities.OpinionTurista;
import pe.edu.upc.examenfinal.repositories.DestinoRepository;
import pe.edu.upc.examenfinal.repositories.OpinionTuristaRepository;
import pe.edu.upc.examenfinal.repositories.UsuarioRepository;

import java.util.List;

@Service
public class OpinionTuristaService {

    private final OpinionTuristaRepository opinionTuristaRepository;
    private final UsuarioRepository usuarioRepository;
    private final DestinoRepository destinoRepository;

    public OpinionTuristaService(OpinionTuristaRepository opinionTuristaRepository,
                                 UsuarioRepository usuarioRepository,
                                 DestinoRepository destinoRepository) {
        this.opinionTuristaRepository = opinionTuristaRepository;
        this.usuarioRepository = usuarioRepository;
        this.destinoRepository = destinoRepository;
    }

    public List<OpinionTurista> findAll() {
        return opinionTuristaRepository.findAll();
    }

    public OpinionTurista create(OpinionTuristaDTO dto) {
        OpinionTurista opinion = new OpinionTurista();
        opinion.setComentario(dto.getComentario());
        opinion.setCalificacion(dto.getCalificacion());

        opinion.setUsuario(usuarioRepository.findById(dto.getUsuarioId()).orElse(null));
        opinion.setDestino(destinoRepository.findById(dto.getDestinoId()).orElse(null));

        return opinionTuristaRepository.save(opinion);
    }

    public OpinionTurista update(Long id, OpinionTuristaDTO dto) {
        OpinionTurista opinion = opinionTuristaRepository.findById(id).orElse(null);
        if (opinion != null) {
            opinion.setComentario(dto.getComentario());
            opinion.setCalificacion(dto.getCalificacion());

            opinion.setUsuario(usuarioRepository.findById(dto.getUsuarioId()).orElse(null));
            opinion.setDestino(destinoRepository.findById(dto.getDestinoId()).orElse(null));

            return opinionTuristaRepository.save(opinion);
        }
        return null;
    }
}
