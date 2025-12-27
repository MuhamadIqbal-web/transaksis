package ui.ft.ccit.faculty.transaksi.barang.controller;


import ui.ft.ccit.faculty.transaksi.barang.view.BarangService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/barangs")
public class BarangViewController {

    private final BarangService service;

    public BarangViewController(BarangService service) {
        this.service = service;
    }

    // LIST BARANG → HTML
    @GetMapping
    public String list(Model model) {
        model.addAttribute("barangs", service.getAll());
        return "barang/list"; // templates/barang/list.html
    }
}
