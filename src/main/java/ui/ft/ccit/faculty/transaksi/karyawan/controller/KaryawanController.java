package ui.ft.ccit.faculty.transaksi.karyawan.controller;

import ui.ft.ccit.faculty.transaksi.karyawan.model.Karyawan;
import ui.ft.ccit.faculty.transaksi.karyawan.view.KaryawanService;

import io.swagger.v3.oas.annotations.Operation;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/karyawan")
public class KaryawanController {

    private final KaryawanService service;

    public KaryawanController(KaryawanService service) {
        this.service = service;
    }

    // GET list
    @GetMapping
    @Operation(summary = "Mengambil daftar karyawan")
    public List<Karyawan> list(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {

        if (page == null && size == null) {
            return service.getAll();
        }

        int p = (page != null && page >= 0) ? page : 0;
        int s = (size != null && size > 0) ? size : 5;

        return service.getAllWithPagination(p, s);
    }

    // GET by ID
    @GetMapping("/{id}")
    @Operation(summary = "Mengambil detail karyawan")
    public Karyawan get(@PathVariable String id) {
        return service.getById(id);
    }

    // SEARCH
    @GetMapping("/search")
    @Operation(summary = "Mencari karyawan berdasarkan nama")
    public List<Karyawan> search(@RequestParam String q) {
        return service.searchByNama(q);
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Membuat karyawan baru")
    public Karyawan create(@RequestBody Karyawan karyawan) {
        return service.save(karyawan);
    }

    // CREATE BULK
    @PostMapping("/bulk")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Membuat karyawan secara bulk")
    public List<Karyawan> createBulk(@RequestBody List<Karyawan> list) {
        return service.saveBulk(list);
    }

    // UPDATE
    @PutMapping("/{id}")
    @Operation(summary = "Memperbarui data karyawan")
    public Karyawan update(@PathVariable String id,
                            @RequestBody Karyawan karyawan) {
        return service.update(id, karyawan);
    }

    // DELETE BULK
    @DeleteMapping("/bulk")
    @Operation(summary = "Menghapus karyawan secara bulk")
    public void deleteBulk(@RequestBody List<String> ids) {
        service.deleteBulk(ids);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @Operation(summary = "Menghapus karyawan")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}