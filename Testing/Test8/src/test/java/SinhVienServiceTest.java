import org.example.SinhVien;
import org.example.SinhVienSerivce;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert
import org.junit.jupiter.api.Test;
public class SinhVienServiceTest {
    private SinhVienSerivce serivce;
    @BeforeEach
    void setUp(){
        serivce = new SinhVienSerivce();
        serivce.addSV(new SinhVien("PH6667","Minh",30,9f,4,"PTPM"));
    }
    @Test
    public void test1(){
        SinhVien sv = new SinhVien("PH6667","Minh",30,8f,4,"PTPM");
        assertTrue(serivce.suaSV(sv));
        assertEquals(8f,serivce.showSV().getFirst().getDiemTrungBinh());
    }
    @Test
    public void test2(){
        SinhVien sv = new SinhVien("PH6667","Minh",30,7f,4,"PTPM");
        assertTrue(serivce.suaSV(sv));
        assertEquals(7f,serivce.showSV().getFirst().getDiemTrungBinh());
    }
    @Test
    public void test3(){
        SinhVien sv = new SinhVien("PH6667","Minh",30,7f,4,"");
        assertThrows(IllegalArgumentException.class,() -> serivce.suaSV(sv));
    }
    @Test
    public void test4(){
        SinhVien sv = new SinhVien("PH6667","",30,7f,4,"PTPM");
        assertThrows(IllegalArgumentException.class,() -> serivce.suaSV(sv));
    }
}
