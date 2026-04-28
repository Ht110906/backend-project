package com.example.workshop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.workshop.model.Workshop;
import com.example.workshop.service.WorkshopService;

import java.io.File;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/workshops")
@CrossOrigin
public class WorkshopController {

    @Autowired
    private WorkshopService service;

    @GetMapping
    public List<Workshop> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Workshop create(@RequestBody Workshop w) {
        return service.create(w);
    }

    // 🔥 FILE UPLOAD
    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) throws IOException {
        String path = "uploads/" + file.getOriginalFilename();
        file.transferTo(new File(path));
        return "Uploaded: " + path;
    }
}
