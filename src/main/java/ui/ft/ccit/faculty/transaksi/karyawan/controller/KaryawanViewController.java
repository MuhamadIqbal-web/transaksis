package ui.ft.ccit.faculty.transaksi.karyawan.controller;

import ui.ft.ccit.faculty.transaksi.karyawan.view.KaryawanService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/karyawans")
public class KaryawanViewController {

    private final KaryawanService service;

    public KaryawanViewController(KaryawanService service) {
        this.service = service;
    }

    // LIST KARYAWAN → HTML
    @GetMapping
    public String list(Model model) {
        model.addAttribute("karyawans", service.getAll());
        return "karyawan/list"; // templates/karyawan/list.html
    }
}
