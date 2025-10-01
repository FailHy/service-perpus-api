package com.pail.peminjaman.service;

import com.pail.peminjaman.model.PeminjamanModel;
import com.pail.peminjaman.repository.PeminjamanRepository;
import com.pail.peminjaman.vo.Anggota;
import com.pail.peminjaman.vo.Buku;
import com.pail.peminjaman.vo.ResponseTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class PeminjamanService {

    @Autowired
    private PeminjamanRepository peminjamanRepository;

    @Autowired
    private RestTemplate restTemplate;

    public PeminjamanModel createPeminjaman(PeminjamanModel peminjaman) {
        return peminjamanRepository.save(peminjaman);
    }

    public List<PeminjamanModel> getAllPeminjaman() {
        return peminjamanRepository.findAll();
    }

    public PeminjamanModel getPeminjamanById(Long id) {
        return peminjamanRepository.findById(id).orElse(null);
    }

    public void deletePeminjaman(Long id) {
        peminjamanRepository.deleteById(id);
    }

    /**
     * Mengambil data peminjaman beserta detail Anggota dan Buku.
     * Aman dari NullPointerException jika data peminjaman tidak ditemukan.
     */
    public ResponseTemplate getPeminjamanWithDetailById(Long id) {
        // 1. Cari data peminjaman
        PeminjamanModel peminjaman = this.getPeminjamanById(id);

        // 2. Jika tidak ditemukan, kembalikan null agar Controller bisa memberi respons 404 Not Found
        if (peminjaman == null) {
            return null;
        }

        // 3. Panggil service lain untuk mendapatkan detail
        Anggota anggota = restTemplate.getForObject("http://ANGGOTA/api/anggota/" + peminjaman.getAnggotaId(), Anggota.class);
        Buku buku = restTemplate.getForObject("http://BUKU/api/buku/" + peminjaman.getBukuId(), Buku.class);

        // 4. Gabungkan semua data dalam satu objek ResponseTemplate
        ResponseTemplate response = new ResponseTemplate();
        response.setPeminjaman(peminjaman);
        response.setAnggota(anggota);
        response.setBuku(buku);

        return response;
    }
}