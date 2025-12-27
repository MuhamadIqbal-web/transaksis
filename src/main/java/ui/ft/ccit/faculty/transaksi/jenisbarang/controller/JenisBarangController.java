package ui.ft.ccit.faculty.transaksi.jenisbarang.controller;

import ui.ft.ccit.faculty.transaksi.jenisbarang.model.JenisBarang;
import ui.ft.ccit.faculty.transaksi.jenisbarang.view.JenisBarangService;

import io.swagger.v3.oas.annotations.Operation;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jenis-barang")
public class JenisBarangController {

    private final JenisBarangService service;

    public JenisBarangController(JenisBarangService service) {
        this.service = service;
    }

    // =========================
    // READ
    // =========================

    @GetMapping
    @Operation(summary = "Ambil semua jenis barang")
    public List<JenisBarang> list(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {

        if (page == null && size == null) {
            return service.getAll();
        }

        int p = (page != null && page >= 0) ? page : 0;
        int s = (size != null && size > 0) ? size : 5;

        return service.getAllWithPagination(p, s);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Ambil jenis barang by ID")
    public JenisBarang get(@PathVariable Integer id) {
        return service.getById(id);
    }

    // =========================
    // CREATE
    // =========================

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Tambah jenis barang")
    public JenisBarang create(
            @RequestBody JenisBarang jenisBarang) {
        return service.save(jenisBarang);
    }

    @PostMapping("/bulk")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Tambah jenis barang bulk")
    public List<JenisBarang> createBulk(
            @RequestBody List<JenisBarang> list) {
        return service.saveBulk(list);
    }

    // =========================
    // UPDATE
    // =========================

    @PutMapping("/{id}")
    @Operation(summary = "Update jenis barang")
    public JenisBarang update(
            @PathVariable Integer id,
            @RequestBody JenisBarang jenisBarang) {
        return service.update(id, jenisBarang);
    }

    // =========================
    // DELETE
    // =========================

    @DeleteMapping("/{id}")
    @Operation(summary = "Hapus jenis barang")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @DeleteMapping("/bulk")
    @Operation(summary = "Hapus jenis barang bulk")
    public void deleteBulk(
            @RequestBody List<Integer> ids) {
        service.deleteBulk(ids);
    }
}
