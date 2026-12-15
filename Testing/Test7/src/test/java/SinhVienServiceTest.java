import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert

import org.example.SinhVien;
import org.example.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class SinhVienServiceTest {
    private SinhVienService service;
    @BeforeEach
    public void setup(){
        service = new SinhVienService();
        service.addSV(new SinhVien("PH6616","Minh",20,7f,4,"PTPM"));
    }
    @Test
    public void test1(){
        SinhVien sv = new SinhVien("PH6616","Minh",20,9f,4,"PTPM");
        assertTrue(service.suaSV(sv));
        assertEquals(9f,service.showSV().getFirst().getDiemTrungBinh());
    }
    @Test
    public void test2(){
        SinhVien sv = new SinhVien("PH6616","Minh",20,8f,4,"PTPM");
        assertTrue(service.suaSV(sv));
        assertEquals(8f,service.showSV().getFirst().getDiemTrungBinh());
    }
    @Test
    public void test3(){
        SinhVien sv = new SinhVien("PH6616","Minh",20,7f,4,"");
        assertThrows(IllegalArgumentException.class,() -> service.suaSV(sv));
    }
    @Test
    public void test4(){
        SinhVien sv = new SinhVien("PH6616","",20,7f,4,"PTPM");
        assertThrows(IllegalArgumentException.class,() -> service.suaSV(sv));
    }
}
