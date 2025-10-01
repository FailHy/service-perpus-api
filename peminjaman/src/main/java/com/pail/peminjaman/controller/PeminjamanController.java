package com.pail.peminjaman.controller;

import com.pail.peminjaman.model.PeminjamanModel;
import com.pail.peminjaman.service.PeminjamanService;
import com.pail.peminjaman.vo.ResponseTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/peminjaman")
public class PeminjamanController {

    @Autowired
    private PeminjamanService peminjamanService;

    @PostMapping
    public PeminjamanModel createPeminjaman(@RequestBody PeminjamanModel peminjaman) {
        return peminjamanService.createPeminjaman(peminjaman);
    }

    @GetMapping
    public List<PeminjamanModel> getAllPeminjaman() {
        return peminjamanService.getAllPeminjaman();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeminjamanModel> getPeminjamanById(@PathVariable Long id) {
        PeminjamanModel peminjaman = peminjamanService.getPeminjamanById(id);
        return peminjaman != null ? ResponseEntity.ok(peminjaman) : ResponseEntity.notFound().build();
    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<ResponseTemplate> getPeminjamanWithDetailById(@PathVariable Long id) {
        ResponseTemplate response = peminjamanService.getPeminjamanWithDetailById(id);
        return response != null ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePeminjaman(@PathVariable Long id) {
        peminjamanService.deletePeminjaman(id);
        return ResponseEntity.noContent().build();
    }
}