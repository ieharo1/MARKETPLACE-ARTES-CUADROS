package com.example.practicanro07.service;
import com.example.practicanro07.dto.ArtistaDto;
import com.example.practicanro07.entity.Artista;
import com.example.practicanro07.repository.ArtistaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;import java.util.stream.Collectors;
@Service @Transactional
public class ArtistaService {
    private final ArtistaRepository repository;
    public ArtistaService(ArtistaRepository repository) { this.repository = repository; }
    public List<ArtistaDto> findAll() { return repository.findAll().stream().map(this::toDto).collect(Collectors.toList()); }
    public ArtistaDto findById(Long id) { return toDto(repository.findById(id).orElseThrow(() -> new RuntimeException("Artista not found"))); }
    public ArtistaDto create(ArtistaDto dto) { Artista entity = toEntity(dto); entity.setId(null); return toDto(repository.save(entity)); }
    public ArtistaDto update(Long id, ArtistaDto dto) { Artista entity = toEntity(dto); entity.setId(id); return toDto(repository.save(entity)); }
    public void delete(Long id) { repository.deleteById(id); }
    private Artista toEntity(ArtistaDto dto) { Artista entity = new Artista(); entity.setNombre(dto.getNombre());
    entity.setBio(dto.getBio());
    entity.setPais(dto.getPais()); return entity; }
    private ArtistaDto toDto(Artista entity) { ArtistaDto dto = new ArtistaDto(); dto.setId(entity.getId());
    dto.setNombre(entity.getNombre());
    dto.setBio(entity.getBio());
    dto.setPais(entity.getPais()); return dto; }
}
