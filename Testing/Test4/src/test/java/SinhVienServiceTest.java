import org.example.SinhVien;
import org.example.SinhVienSerivce;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert
import org.junit.jupiter.api.Test;
public class SinhVienServiceTest {
    private SinhVienSerivce serivce;
    @BeforeEach
    public void setUp(){
        serivce = new SinhVienSerivce();
        serivce.addSV(new SinhVien("PH6633","Minh",30,6f,3,"PTPM"));
    }
    @Test
    public void test1(){
        SinhVien sv = new SinhVien("PH6633","Minh",30,7f,3,"PTPM");
        assertTrue(serivce.suaSinhVien(sv));
        assertEquals(7f,serivce.getSV().getFirst().getDiemTrungBinh());
    }
    @Test
    public void test2(){
        SinhVien sv = new SinhVien("PH6633","Minh",30,9f,3,"PTPM");
        assertTrue(serivce.suaSinhVien(sv));
        assertEquals(9f,serivce.getSV().getFirst().getDiemTrungBinh());
    }
    @Test
    public void test3(){
        SinhVien sv = new SinhVien("PH6633","",30,9f,3,"PTPM");
        assertThrows(IllegalArgumentException.class, () -> serivce.suaSinhVien(sv));
    }
    @Test
    public void test4(){
        SinhVien sv = new SinhVien("PH6633","Minh",30,9f,3,"");
        assertThrows(IllegalArgumentException.class, () -> serivce.suaSinhVien(sv));
    }
}
