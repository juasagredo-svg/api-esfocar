package cl.duoc.esfocar.api.service;

import cl.duoc.esfocar.api.dto.DocumentoDto;
import cl.duoc.esfocar.api.model.Documento;
import cl.duoc.esfocar.api.repository.DocumentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Service
public class DocumentoService {
    @Autowired private DocumentoRepository repository;

    public List<Documento> listarPorUsuario(String usuarioEmail) {
        if (usuarioEmail == null || usuarioEmail.isBlank()) {
            return repository.findAll();
        }
        return repository.findByUsuarioEmail(usuarioEmail.trim().toLowerCase());
    }

    public Documento registrar(DocumentoDto dto) {
        Documento doc = new Documento();
        doc.setUsuarioEmail(dto.usuarioEmail().trim().toLowerCase());
        doc.setTitulo(dto.titulo().trim());
        doc.setNombreArchivo(dto.nombreArchivo().trim());
        doc.setMimeType(dto.mimeType());
        doc.setSizeBytes(dto.sizeBytes());
        if (dto.fecha() > 0) {
            doc.setCreadoEn(LocalDateTime.ofInstant(Instant.ofEpochMilli(dto.fecha()), ZoneId.systemDefault()));
        }
        return repository.save(doc);
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Documento no encontrado");
        }
        repository.deleteById(id);
    }
}
