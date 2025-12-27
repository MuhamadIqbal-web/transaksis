package ui.ft.ccit.faculty.transaksi.karyawan.model;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface KaryawanRepository extends JpaRepository<Karyawan, String> {

    // cari karyawan berdasarkan nama
    List<Karyawan> findByNamaContainingIgnoreCase(String keyword);

    // hitung ID untuk bulk delete
    long countByIdKaryawanIn(List<String> ids);
}