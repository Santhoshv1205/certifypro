package com.skillsync.controller;

import com.skillsync.model.Certificate;
import com.skillsync.repository.CertificateRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/certificates")
@CrossOrigin("*")
public class CertificateController {

    private final CertificateRepository repo;

    public CertificateController(CertificateRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Certificate issueCertificate(@RequestBody Certificate cert) {
        return repo.save(cert);
    }

    @GetMapping("/{id}")
    public Certificate verifyCertificate(@PathVariable String id) {
        return repo.findByCertificateId(id).orElse(null);
    }

    @GetMapping
    public List<Certificate> getAll() {
        return repo.findAll();
    }
}
