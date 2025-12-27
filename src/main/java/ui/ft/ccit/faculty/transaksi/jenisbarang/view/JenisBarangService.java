package ui.ft.ccit.faculty.transaksi.jenisbarang.view;

import ui.ft.ccit.faculty.transaksi.DataAlreadyExistsException;
import ui.ft.ccit.faculty.transaksi.DataNotFoundException;
import ui.ft.ccit.faculty.transaksi.jenisbarang.model.JenisBarang;
import ui.ft.ccit.faculty.transaksi.jenisbarang.model.JenisBarangRepository;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class JenisBarangService {

    private final JenisBarangRepository repository;

    public JenisBarangService(JenisBarangRepository repository) {
        this.repository = repository;
    }

    // =========================
    // READ
    // =========================

    public List<JenisBarang> getAll() {
        return repository.findAll();
    }

    public List<JenisBarang> getAllWithPagination(int page, int size) {
        return repository
                .findAll(PageRequest.of(page, size))
                .getContent();
    }

    public JenisBarang getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new DataNotFoundException(
                                "JenisBarang", String.valueOf(id)));
    }

    // =========================
    // CREATE
    // =========================

    public JenisBarang save(JenisBarang jenisBarang) {

        if (jenisBarang.getNamaJenis() == null ||
            jenisBarang.getNamaJenis().isBlank()) {
            throw new IllegalArgumentException(
                    "Nama jenis barang wajib diisi");
        }

        if (repository.existsByNamaJenisIgnoreCase(
                jenisBarang.getNamaJenis())) {
            throw new DataAlreadyExistsException(
                    "JenisBarang",
                    jenisBarang.getNamaJenis());
        }

        return repository.save(jenisBarang);
    }

    public List<JenisBarang> saveBulk(List<JenisBarang> list) {

        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException(
                    "List jenis barang tidak boleh kosong");
        }

        for (JenisBarang jb : list) {
            if (jb.getNamaJenis() == null ||
                jb.getNamaJenis().isBlank()) {
                throw new IllegalArgumentException(
                        "Nama jenis barang wajib diisi");
            }

            if (repository.existsByNamaJenisIgnoreCase(
                    jb.getNamaJenis())) {
                throw new DataAlreadyExistsException(
                        "JenisBarang",
                        jb.getNamaJenis());
            }
        }

        return repository.saveAll(list);
    }

    // =========================
    // UPDATE
    // =========================

    public JenisBarang update(Integer id, JenisBarang updated) {

        JenisBarang existing = getById(id);

        existing.setNamaJenis(updated.getNamaJenis());

        return repository.save(existing);
    }

    // =========================
    // DELETE
    // =========================

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new DataNotFoundException(
                    "JenisBarang", String.valueOf(id));
        }
        repository.deleteById(id);
    }

    public void deleteBulk(List<Integer> ids) {

        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException(
                    "List ID tidak boleh kosong");
        }

        long count = repository.countByIdJenisBarangIn(ids);
        if (count != ids.size()) {
            throw new IllegalStateException(
                    "Sebagian ID tidak ditemukan");
        }

        repository.deleteAllById(ids);
    }
}
