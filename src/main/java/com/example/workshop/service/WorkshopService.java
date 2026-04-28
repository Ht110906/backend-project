package com.example.workshop.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.workshop.model.Workshop;
import com.example.workshop.repository.WorkshopRepository;

import java.util.List;

@Service
public class WorkshopService {

    @Autowired
    private WorkshopRepository repo;

    public List<Workshop> getAll() {
        return repo.findAll();
    }

    public Workshop create(Workshop w) {
        return repo.save(w);
    }
}
