import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert

import org.example.KhachHang;
import org.example.KhachHangService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class KhachHangServiceTest {
    private KhachHangService khachHangService;
    @BeforeEach
    public void setUp(){
        khachHangService = new KhachHangService();
    }

    @Test
    public void test1(){
       KhachHang kh = new  KhachHang("PK11223","Minh",20,-1,"Dong");
       assertThrows(NullPointerException.class, () -> {khachHangService.addKhachHang(kh);});
    }
    @Test
    public void test2(){
        KhachHang kh = new  KhachHang("PK11223","Minh",20,10001,"Dong");
        assertThrows(NullPointerException.class, () -> {khachHangService.addKhachHang(kh);});
    }
    @Test
    public void test3(){
        KhachHang kh = new  KhachHang("PK11223","Minh",20,10000,"Dong");
        assertTrue(khachHangService.addKhachHang(kh));
    }
    @Test
    public void test4(){
        KhachHang kh = new  KhachHang("PK11223","Minh",20,9999,"Dong");
        assertTrue(khachHangService.addKhachHang(kh));
    }
    @Test
    public void test5(){
        KhachHang kh = new  KhachHang("PK11223","Minh",20,0,"Dong");
        assertTrue(khachHangService.addKhachHang(kh));
    }
    @Test
    public void test6(){
        KhachHang kh = new  KhachHang("PK11223","Minh",20,1,"Dong");
        assertTrue(khachHangService.addKhachHang(kh));
    }
}
