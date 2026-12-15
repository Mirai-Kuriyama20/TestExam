import org.example.CheckYear;
import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class CheckYearTest {
   private CheckYear checkYear;
   @BeforeEach
    public void setUp(){
       checkYear = new CheckYear();
   }
   @Test
    public void test1(){
    int year = 0;
    assertThrows(IllegalArgumentException.class,() -> checkYear.checkYear(year));
   }
   @Test
    public void test2(){
       int year = 10000;
       assertThrows(IllegalArgumentException.class,() -> checkYear.checkYear(year));
   }
   @Test
    public void test3(){
       int year = 1;
       assertFalse(checkYear.checkYear(year));
   }
   @Test
    public void test4(){
       int year = 2;
       assertFalse(checkYear.checkYear(year));
   }
   @Test
    public void test5(){
       int year = 9998;
       assertFalse(checkYear.checkYear(year));
   }
   @Test
    public void test6(){
       int year = 9999;
       assertFalse(checkYear.checkYear(year));
   }
   @Test
    public void test7(){
       int year = 4000;
       assertTrue(checkYear.checkYear(year));
   }
}
