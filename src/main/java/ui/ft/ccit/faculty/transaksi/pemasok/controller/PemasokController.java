package ui.ft.ccit.faculty.transaksi.pemasok.controller;

import ui.ft.ccit.faculty.transaksi.pemasok.model.Pemasok;
import ui.ft.ccit.faculty.transaksi.pemasok.view.PemasokService;

import io.swagger.v3.oas.annotations.Operation;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pemasok")
public class PemasokController {

    private final PemasokService service;

    public PemasokController(PemasokService service) {
        this.service = service;
    }

    // =========================
    // READ
    // =========================

    @GetMapping
    @Operation(
        summary = "Mengambil semua pemasok",
        description = "Mengambil seluruh data pemasok"
    )
    public List<Pemasok> list() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Mengambil detail pemasok",
        description = "Mengambil satu pemasok berdasarkan ID"
    )
    public Pemasok get(@PathVariable String id) {
        return service.getById(id);
    }

    // =========================
    // CREATE
    // =========================

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
        summary = "Menambahkan pemasok",
        description = "Menambahkan satu data pemasok baru"
    )
    public Pemasok create(@RequestBody Pemasok pemasok) {
        return service.save(pemasok);
    }

    // =========================
    // UPDATE
    // =========================

    @PutMapping("/{id}")
    @Operation(
        summary = "Mengupdate pemasok",
        description = "Memperbarui data pemasok berdasarkan ID"
    )
    public Pemasok update(
            @PathVariable String id,
            @RequestBody Pemasok pemasok
    ) {
        return service.update(id, pemasok);
    }

    // =========================
    // DELETE
    // =========================

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
        summary = "Menghapus pemasok",
        description = "Menghapus satu pemasok berdasarkan ID"
    )
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
