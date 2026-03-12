package com.example.practicanro07.service;
import com.example.practicanro07.dto.ObraDto;
import com.example.practicanro07.entity.Obra;
import com.example.practicanro07.repository.ObraRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;import java.util.stream.Collectors;
@Service @Transactional
public class ObraService {
    private final ObraRepository repository;
    public ObraService(ObraRepository repository) { this.repository = repository; }
    public List<ObraDto> findAll() { return repository.findAll().stream().map(this::toDto).collect(Collectors.toList()); }
    public ObraDto findById(Long id) { return toDto(repository.findById(id).orElseThrow(() -> new RuntimeException("Obra not found"))); }
    public ObraDto create(ObraDto dto) { Obra entity = toEntity(dto); entity.setId(null); return toDto(repository.save(entity)); }
    public ObraDto update(Long id, ObraDto dto) { Obra entity = toEntity(dto); entity.setId(id); return toDto(repository.save(entity)); }
    public void delete(Long id) { repository.deleteById(id); }
    private Obra toEntity(ObraDto dto) { Obra entity = new Obra(); entity.setTitulo(dto.getTitulo());
    entity.setDescripcion(dto.getDescripcion());
    entity.setPrecio(dto.getPrecio());
    entity.setArtistaId(dto.getArtistaId());
    entity.setCategoriaId(dto.getCategoriaId());
    entity.setImagenUrl(dto.getImagenUrl()); return entity; }
    private ObraDto toDto(Obra entity) { ObraDto dto = new ObraDto(); dto.setId(entity.getId());
    dto.setTitulo(entity.getTitulo());
    dto.setDescripcion(entity.getDescripcion());
    dto.setPrecio(entity.getPrecio());
    dto.setArtistaId(entity.getArtistaId());
    dto.setCategoriaId(entity.getCategoriaId());
    dto.setImagenUrl(entity.getImagenUrl()); return dto; }
}
