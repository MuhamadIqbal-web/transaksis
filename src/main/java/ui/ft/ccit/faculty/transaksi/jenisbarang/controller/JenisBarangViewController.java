package ui.ft.ccit.faculty.transaksi.jenisbarang.controller;

import ui.ft.ccit.faculty.transaksi.jenisbarang.view.JenisBarangService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/jenisbarang")
public class JenisBarangViewController {

    private final JenisBarangService service;

    public JenisBarangViewController(JenisBarangService service) {
        this.service = service;
    }

    // TAMPILKAN LIST JENIS BARANG (HTML)
    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "jenisbarang/list"; // templates/jenisbarang/list.html
    }
}
