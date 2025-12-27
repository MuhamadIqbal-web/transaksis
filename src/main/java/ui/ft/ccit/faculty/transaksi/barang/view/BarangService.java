package ui.ft.ccit.faculty.transaksi.barang.view;

import ui.ft.ccit.faculty.transaksi.DataAlreadyExistsException;
import ui.ft.ccit.faculty.transaksi.DataNotFoundException;

import ui.ft.ccit.faculty.transaksi.barang.model.Barang;
import ui.ft.ccit.faculty.transaksi.barang.model.BarangRepository;

import ui.ft.ccit.faculty.transaksi.jenisbarang.model.JenisBarang;
import ui.ft.ccit.faculty.transaksi.jenisbarang.model.JenisBarangRepository;

import ui.ft.ccit.faculty.transaksi.pemasok.model.Pemasok;
import ui.ft.ccit.faculty.transaksi.pemasok.model.PemasokRepository;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BarangService {

    private final BarangRepository barangRepository;
    private final JenisBarangRepository jenisBarangRepository;
    private final PemasokRepository pemasokRepository;

    public BarangService(
            BarangRepository barangRepository,
            JenisBarangRepository jenisBarangRepository,
            PemasokRepository pemasokRepository
    ) {
        this.barangRepository = barangRepository;
        this.jenisBarangRepository = jenisBarangRepository;
        this.pemasokRepository = pemasokRepository;
    }

    // ================== READ ==================

    public List<Barang> getAll() {
        return barangRepository.findAll();
    }

    public List<Barang> getAllWithPagination(int page, int size) {
        return barangRepository
                .findAll(PageRequest.of(page, size))
                .getContent();
    }

    public Barang getById(String id) {
        return barangRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Barang", id));
    }

    public List<Barang> searchByNama(String keyword) {
        return barangRepository.findByNamaContainingIgnoreCase(keyword);
    }

    // ================== CREATE ==================

    public Barang save(Barang barang) {

        if (barang.getIdBarang() == null || barang.getIdBarang().isBlank()) {
            throw new IllegalArgumentException("idBarang wajib diisi");
        }

        if (barangRepository.existsById(barang.getIdBarang())) {
            throw new DataAlreadyExistsException("Barang", barang.getIdBarang());
        }

        return barangRepository.save(barang);
    }

    public List<Barang> saveBulk(List<Barang> barangList) {

        if (barangList == null || barangList.isEmpty()) {
            throw new IllegalArgumentException("Data barang tidak boleh kosong");
        }

        if (barangList.size() > 100) {
            throw new IllegalArgumentException("Maksimal 100 data per bulk insert");
        }

        for (Barang barang : barangList) {
            if (barang.getIdBarang() == null || barang.getIdBarang().isBlank()) {
                throw new IllegalArgumentException("idBarang wajib diisi untuk setiap barang");
            }

            if (barangRepository.existsById(barang.getIdBarang())) {
                throw new DataAlreadyExistsException("Barang", barang.getIdBarang());
            }
        }

        return barangRepository.saveAll(barangList);
    }

    // ================== UPDATE ==================

    public Barang update(String id, Barang updated) {

        Barang existing = getById(id);

        existing.setNama(updated.getNama());
        existing.setStok(updated.getStok());
        existing.setHarga(updated.getHarga());
        existing.setPersenLaba(updated.getPersenLaba());
        existing.setDiskon(updated.getDiskon());
        existing.setIdJenisBarang(updated.getIdJenisBarang());
        existing.setIdPemasok(updated.getIdPemasok());

        return barangRepository.save(existing);
    }

    // ================== DELETE ==================

    public void delete(String id) {

        if (!barangRepository.existsById(id)) {
            throw new DataNotFoundException("Barang", id);
        }

        barangRepository.deleteById(id);
    }

    public void deleteBulk(List<String> ids) {

        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("List ID tidak boleh kosong");
        }

        if (ids.size() > 100) {
            throw new IllegalArgumentException("Maksimal 100 data per bulk delete");
        }

        long existingCount = barangRepository.countByIdBarangIn(ids);
        if (existingCount != ids.size()) {
            throw new IllegalStateException("Sebagian ID tidak ditemukan, operasi dibatalkan");
        }

        barangRepository.deleteAllById(ids);
    }

    // ================== SUPPORT UI (DROPDOWN FK) ==================

    public List<JenisBarang> getAllJenisBarang() {
        return jenisBarangRepository.findAll();
    }

    public List<Pemasok> getAllPemasok() {
        return pemasokRepository.findAll();
    }
}
