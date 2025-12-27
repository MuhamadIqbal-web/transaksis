package ui.ft.ccit.faculty.transaksi.transaksi.view;

import ui.ft.ccit.faculty.transaksi.DataAlreadyExistsException;
import ui.ft.ccit.faculty.transaksi.DataNotFoundException;
import ui.ft.ccit.faculty.transaksi.transaksi.model.Transaksi;
import ui.ft.ccit.faculty.transaksi.transaksi.model.TransaksiRepository;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TransaksiService {

    private final TransaksiRepository repository;

    public TransaksiService(TransaksiRepository repository) {
        this.repository = repository;
    }

    // READ
    public List<Transaksi> getAll() {
        return repository.findAll();
    }

    public List<Transaksi> getAllWithPagination(int page, int size) {
        return repository
                .findAll(PageRequest.of(page, size))
                .getContent();
    }

    public Transaksi getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Transaksi", id));
    }

    public List<Transaksi> getByPelanggan(String idPelanggan) {
        return repository.findByIdPelanggan(idPelanggan);
    }

    public List<Transaksi> getByKaryawan(String idKaryawan) {
        return repository.findByIdKaryawan(idKaryawan);
    }

    // CREATE
    public Transaksi save(Transaksi transaksi) {

        if (transaksi.getKodeTransaksi() == null || transaksi.getKodeTransaksi().isBlank()) {
            throw new IllegalArgumentException("kodeTransaksi wajib diisi");
        }

        if (repository.existsById(transaksi.getKodeTransaksi())) {
            throw new DataAlreadyExistsException("Transaksi", transaksi.getKodeTransaksi());
        }

        return repository.save(transaksi);
    }

    public List<Transaksi> saveBulk(List<Transaksi> list) {

        for (Transaksi t : list) {
            if (repository.existsById(t.getKodeTransaksi())) {
                throw new DataAlreadyExistsException("Transaksi", t.getKodeTransaksi());
            }
        }

        return repository.saveAll(list);
    }

    // DELETE
    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new DataNotFoundException("Transaksi", id);
        }
        repository.deleteById(id);
    }

    public void deleteBulk(List<String> ids) {

        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("List ID tidak boleh kosong");
        }

        long count = repository.countByKodeTransaksiIn(ids);
        if (count != ids.size()) {
            throw new IllegalStateException("Sebagian ID tidak ditemukan");
        }

        repository.deleteAllById(ids);
    }
}
