import org.example.SinhVien;
import org.example.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert
import org.junit.jupiter.api.Test;
public class SinhVienSerivceTest {
    private SinhVienService service;
    @BeforeEach
    public void setup(){
        service = new SinhVienService();
        service.addSinhVien(new SinhVien("PH6633","Minh",20,7f,4,"PTPM"));
    }
    @Test
    public void test1(){
        SinhVien sv = new SinhVien("PH6633","Minh",20,8f,4,"PTPM");
        assertTrue(service.suaSinhVien(sv));
        assertEquals(8f,service.getSinhVien().getFirst().getDiemTrungBinh());
    }
    @Test
    public void test2(){
        SinhVien sv = new SinhVien("PH6633","Minh",20,-9f,4,"PTPM");
        assertThrows(IllegalArgumentException.class,() -> service.suaSinhVien(sv));
    }
    @Test
    public void test3(){
        SinhVien sv =  new SinhVien("PH6633","Minh",20,20f,4,"PTPM");
        assertThrows(IllegalArgumentException.class,() -> service.suaSinhVien(sv));
    }
    @Test
    public void test4(){
        SinhVien sv = new SinhVien("PH6633","",20,20f,4,"");
        assertThrows(IllegalArgumentException.class, () -> service.suaSinhVien(sv));
    }
    @Test
    public void test5(){
        SinhVien sv = new SinhVien("PH1","Minh",20,20f,4,"PTPM");
        assertThrows(IllegalArgumentException.class,() -> service.suaSinhVien(sv));
    }
}
