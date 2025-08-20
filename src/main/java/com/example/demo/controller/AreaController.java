package com.example.demo.controller;

import com.example.demo.model.Area;
import com.example.demo.service.AreaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/areas")
@CrossOrigin(origins = "*") // permitir peticiones desde tu frontend
public class AreaController {

    private final AreaService service;

    public AreaController(AreaService service) {
        this.service = service;
    }

    // READ
    @GetMapping
    public List<Area> getAll() {
        return service.findAll();
    }

    // CREATE
    @PostMapping
    public Area create(@RequestBody Area area) {
        return service.save(area);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Area> update(@PathVariable Long id, @RequestBody Area area) {
        return service.findById(id)
                .map(existing -> {
                    area.setIdArea(id);
                    return ResponseEntity.ok(service.save(area));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.findById(id)
                .map(existing -> {
                    service.delete(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}