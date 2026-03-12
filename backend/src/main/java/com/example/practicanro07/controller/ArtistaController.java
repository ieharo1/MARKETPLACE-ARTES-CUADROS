package com.example.practicanro07.controller;
import com.example.practicanro07.dto.ArtistaDto;
import com.example.practicanro07.service.ArtistaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/artistas")
public class ArtistaController {
    private final ArtistaService service;
    public ArtistaController(ArtistaService service) { this.service = service; }
    @GetMapping public List<ArtistaDto> findAll() { return service.findAll(); }
    @GetMapping("/<built-in function id>") public ArtistaDto findById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public ArtistaDto create(@RequestBody ArtistaDto dto) { return service.create(dto); }
    @PutMapping("/<built-in function id>") public ArtistaDto update(@PathVariable Long id, @RequestBody ArtistaDto dto) { return service.update(id, dto); }
    @DeleteMapping("/<built-in function id>") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
