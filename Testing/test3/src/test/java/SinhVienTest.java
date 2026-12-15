import org.example.SinhVien;
import org.example.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert
import org.junit.jupiter.api.Test;
public class SinhVienTest {
    private SinhVienService service;
    @BeforeEach
    void setUp(){
        service = new SinhVienService();
        service.themSinhVien(new SinhVien("PH6633","Minh",23,6.8f,3,"PTPM"));
    }
    @Test
    void test1(){
        SinhVien sv = new SinhVien("PH6633","Minh",23,9.8f,3,"PTPM");
        assertTrue(service.suaSinhVien(sv));
        assertEquals(9.8f,service.getListSV().getFirst().getDiemTrungBinh());
    }
    @Test
    void test2(){
        SinhVien sv = new SinhVien("PH6633","Minh",23,8.8f,3,"PTPM");
        assertTrue(service.suaSinhVien(sv));
        assertEquals(8.8f,service.getListSV().getFirst().getDiemTrungBinh());
    }
    @Test
    void Test3(){
        SinhVien sv = new SinhVien("PH6633","Minh",23,9.9f,3,"PTPM");
        assertTrue(service.suaSinhVien(sv));
        assertEquals(9.9f,service.getListSV().getFirst().getDiemTrungBinh());
    }
    @Test
    void test4(){
        SinhVien sv = new SinhVien("PH6633","Minh",23,8.8f,3,"");
        assertThrows(IllegalArgumentException.class,() -> service.suaSinhVien(sv));
    }
    @Test
    void test5(){
        SinhVien sv = new SinhVien("PH6633","",23,8.8f,3,"PTPM");
        assertThrows(IllegalArgumentException.class,() -> service.suaSinhVien(sv));
    }
}
