package ui.ft.ccit.faculty.transaksi.transaksi.controller;

import ui.ft.ccit.faculty.transaksi.transaksi.model.Transaksi;
import ui.ft.ccit.faculty.transaksi.transaksi.view.TransaksiService;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transaksi")
public class TransaksiController {

    private final TransaksiService service;

    public TransaksiController(TransaksiService service) {
        this.service = service;
    }

    // GET ALL
    @GetMapping
    @Operation(summary = "Mengambil semua transaksi")
    public List<Transaksi> list(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {

        if (page == null && size == null) {
            return service.getAll();
        }

        int p = (page != null && page >= 0) ? page : 0;
        int s = (size != null && size > 0) ? size : 5;

        return service.getAllWithPagination(p, s);
    }

    // GET BY ID
    @GetMapping("/{id}")
    @Operation(summary = "Mengambil transaksi berdasarkan kode")
    public Transaksi get(@PathVariable String id) {
        return service.getById(id);
    }

    // GET BY PELANGGAN
    @GetMapping("/pelanggan/{id}")
    public List<Transaksi> byPelanggan(@PathVariable String id) {
        return service.getByPelanggan(id);
    }

    // GET BY KARYAWAN
    @GetMapping("/karyawan/{id}")
    public List<Transaksi> byKaryawan(@PathVariable String id) {
        return service.getByKaryawan(id);
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transaksi create(@RequestBody Transaksi transaksi) {
        return service.save(transaksi);
    }

    // CREATE BULK
    @PostMapping("/bulk")
    @ResponseStatus(HttpStatus.CREATED)
    public List<Transaksi> createBulk(@RequestBody List<Transaksi> list) {
        return service.saveBulk(list);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    // DELETE BULK
    @DeleteMapping("/bulk")
    public void deleteBulk(@RequestBody List<String> ids) {
        service.deleteBulk(ids);
    }
}
