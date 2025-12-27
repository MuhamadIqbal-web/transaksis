package ui.ft.ccit.faculty.transaksi.pelanggan.view;


import ui.ft.ccit.faculty.transaksi.DataAlreadyExistsException;
import ui.ft.ccit.faculty.transaksi.DataNotFoundException;
import ui.ft.ccit.faculty.transaksi.pelanggan.model.Pelanggan;
import ui.ft.ccit.faculty.transaksi.pelanggan.model.PelangganRepository;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PelangganService {

    private final PelangganRepository repository;

    public PelangganService(PelangganRepository repository) {
        this.repository = repository;
    }

    // READ
    public List<Pelanggan> getAll() {
        return repository.findAll();
    }

    public List<Pelanggan> getAllWithPagination(int page, int size) {
        return repository.findAll(PageRequest.of(page, size)).getContent();
    }

    public Pelanggan getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Pelanggan", id));
    }

    public List<Pelanggan> searchByNama(String keyword) {
        return repository.findByNamaContainingIgnoreCase(keyword);
    }

    // CREATE
    public Pelanggan save(Pelanggan pelanggan) {

        if (pelanggan.getIdPelanggan() == null || pelanggan.getIdPelanggan().isBlank()) {
            throw new IllegalArgumentException("idPelanggan wajib diisi");
        }

        if (repository.existsById(pelanggan.getIdPelanggan())) {
            throw new DataAlreadyExistsException("Pelanggan", pelanggan.getIdPelanggan());
        }

        return repository.save(pelanggan);
    }

    public List<Pelanggan> saveBulk(List<Pelanggan> list) {

        for (Pelanggan p : list) {
            if (p.getIdPelanggan() == null || p.getIdPelanggan().isBlank()) {
                throw new IllegalArgumentException("idPelanggan wajib diisi");
            }

            if (repository.existsById(p.getIdPelanggan())) {
                throw new DataAlreadyExistsException("Pelanggan", p.getIdPelanggan());
            }
        }

        return repository.saveAll(list);
    }

    // UPDATE
    public Pelanggan update(String id, Pelanggan updated) {

        Pelanggan existing = getById(id);

        existing.setNama(updated.getNama());
        existing.setAlamat(updated.getAlamat());
        existing.setTelepon(updated.getTelepon());
        existing.setEmail(updated.getEmail());

        return repository.save(existing);
    }

    // DELETE
    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new DataNotFoundException("Pelanggan", id);
        }
        repository.deleteById(id);
    }

    public void deleteBulk(List<String> ids) {

        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("List ID tidak boleh kosong");
        }

        if (ids.size() > 100) {
            throw new IllegalArgumentException("Maksimal 100 data per bulk delete");
        }

        long count = repository.countByIdPelangganIn(ids);
        if (count != ids.size()) {
            throw new IllegalStateException("Sebagian ID tidak ditemukan");
        }

        repository.deleteAllById(ids);
    }
}