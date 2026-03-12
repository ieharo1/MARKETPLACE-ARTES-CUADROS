package com.example.practicanro07.controller;
import com.example.practicanro07.dto.ObraDto;
import com.example.practicanro07.service.ObraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/obras")
public class ObraController {
    private final ObraService service;
    public ObraController(ObraService service) { this.service = service; }
    @GetMapping public List<ObraDto> findAll() { return service.findAll(); }
    @GetMapping("/<built-in function id>") public ObraDto findById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public ObraDto create(@RequestBody ObraDto dto) { return service.create(dto); }
    @PutMapping("/<built-in function id>") public ObraDto update(@PathVariable Long id, @RequestBody ObraDto dto) { return service.update(id, dto); }
    @DeleteMapping("/<built-in function id>") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
