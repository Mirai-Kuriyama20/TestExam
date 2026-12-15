import org.example.SinhVien;
import org.example.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert
public class SinhVienServiceTest {
    private SinhVienService service;
    @BeforeEach
    public void setUp(){
        service = new SinhVienService();
        service.addSinhVien(new SinhVien("PH6611","Minh",30,8f,4,"PTPM"));
    }
    @Test
    public void test1(){
        SinhVien sv = new  SinhVien("PH6611","Minh",30,9f,4,"PTPM");
        assertTrue(service.suaSinhVien(sv));
        assertEquals(9f,service.getSinhVien().getFirst().getDiemTrungBinh());
    }
    @Test
    public void test2(){
        SinhVien sv = new SinhVien("PH6611","Minh",30,6f,4,"PTPM");
        assertTrue(service.suaSinhVien(sv));
        assertEquals(6f,service.getSinhVien().getFirst().getDiemTrungBinh());
    }
    @Test
    public void test3(){
        SinhVien sv = new SinhVien("PH6611","Minh",30,8f,4,"");
        assertThrows(IllegalArgumentException.class, () -> service.suaSinhVien(sv));
    }
    @Test
    public void test4(){
        SinhVien sv = new SinhVien("PH6611","",30,8f,4,"PTPM");
        assertThrows(IllegalArgumentException.class, () -> service.suaSinhVien(sv));
    }
}
