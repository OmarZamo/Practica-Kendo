package com.example.demo.service;

import com.example.demo.model.Area;
import com.example.demo.repository.AreaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AreaService {

    private final AreaRepository repository;

    public AreaService(AreaRepository repository) {
        this.repository = repository;
    }

    public List<Area> findAll() {
        return repository.findAll();
    }

    public Optional<Area> findById(Long id) {
        return repository.findById(id);
    }

    public Area save(Area area) {
        return repository.save(area);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
