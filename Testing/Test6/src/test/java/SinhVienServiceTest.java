import org.example.SinhVIenService;
import org.example.SinhVien;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.example.addCaculator;
import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert

public class SinhVienServiceTest {
    private SinhVIenService service;
    @BeforeEach
    void setUp() {
        service = new SinhVIenService();
        service.addSinhVien(new SinhVien("PH44321","Minh",30,7f,3,"PTPM"));
    }
    @Test
    public void test1(){
        SinhVien sv = new  SinhVien("PH44321","Minh",30,8f,3,"PTPM");
        assertTrue(service.setSinhVien(sv));
        assertEquals(8f,service.getSinhVien().getFirst().getDiemTrungBinh());
    }
    @Test
    public void test2(){
        SinhVien sv = new SinhVien("PH44321","Minh",30,9f,3,"PTPM");
        assertTrue(service.setSinhVien(sv));
        assertEquals(9f,service.getSinhVien().getFirst().getDiemTrungBinh());
    }
    @Test
    public void test3(){
        SinhVien sv = new SinhVien("PH44321","Minh",30,7f,3,"");
        assertEquals(7f,service.getSinhVien().getFirst().getDiemTrungBinh());
    }
    @Test
    public void test4(){
        SinhVien sv = new SinhVien("PH44321","",30,7f,3,"PTPM");
        assertEquals(7f,service.getSinhVien().getFirst().getDiemTrungBinh());
    }
}
