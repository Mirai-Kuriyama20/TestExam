
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SinhVienServiceTest {
    private SinhVienService service;

    @BeforeEach
    void setUp() {
        service = new SinhVienService();
        service.themSinhVien(new SinhVien("PH12345", "Nguyen Van A", 20, 7.5f, 4, "PTPM Java"));
    }

    // --- TEST PHÂN VÙNG & BIÊN CHO ĐIỂM (0 - 10) ---

    @Test
    void testSua_DiemHopLe() {
        SinhVien sv = new SinhVien("PH12345", "Nguyen Van A", 20, 8.0f, 5, "Web");
        assertTrue(service.suaSinhVien(sv));
        assertEquals(8.0f, service.getAll().getFirst().getDiemTrungBinh());
    }

    @Test
    void testSua_BienDuoiHopLe_0() {
        SinhVien sv = new SinhVien("PH12345", "Nguyen Van A", 20, 0.0f, 4, "PTPM Java");
        assertTrue(service.suaSinhVien(sv));
        assertEquals(0.0f, service.getAll().getFirst().getDiemTrungBinh());
    }

    @Test
    void testSua_BienTrenHopLe_10() {
        SinhVien sv = new SinhVien("PH12345", "Nguyen Van A", 20, 10.0f, 4, "PTPM Java");
        assertTrue(service.suaSinhVien(sv));
        assertEquals(10.0f, service.getAll().getFirst().getDiemTrungBinh());
    }

    @Test
    void testSua_NgoaiBienDuoi_Am() {
        SinhVien sv = new SinhVien("PH12345", "Nguyen Van A", 20, -0.1f, 4, "PTPM Java");
        assertThrows(IllegalArgumentException.class, () -> service.suaSinhVien(sv));
    }

    @Test
    void testSua_NgoaiBienTren_LonHon10() {
        SinhVien sv = new SinhVien("PH12345", "Nguyen Van A", 20, 10.1f, 4, "PTPM Java");
        assertThrows(IllegalArgumentException.class, () -> service.suaSinhVien(sv));
    }

    // --- TEST VALIDATE KHÔNG ĐƯỢC ĐỂ TRỐNG ---

    @Test
    void testSua_TrongMaSV() {
        SinhVien sv = new SinhVien("PH11111", "Nguyen Van A", 20, 8.0f, 4, "PTPM Java");
        assertThrows(IllegalArgumentException.class, () -> service.suaSinhVien(sv));
    }

    @Test
    void testSua_TrongTen() {
        SinhVien sv = new SinhVien("PH12345", "", 20, 8.0f, 4, "PTPM Java");
        assertThrows(IllegalArgumentException.class, () -> service.suaSinhVien(sv));
    }

    @Test
    void testSua_TrongChuyenNganh() {
        SinhVien sv = new SinhVien("PH12345", "Nguyen Van A", 20, 8.0f, 4, "");
        assertThrows(IllegalArgumentException.class, () -> service.suaSinhVien(sv));
    }
    @Test
    void testSua(){
        SinhVien sv = new SinhVien();
        assertThrows(IllegalArgumentException.class,() -> service.suaSinhVien(sv));
    }
}
