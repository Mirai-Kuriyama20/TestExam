import org.example.addCaculator;
import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class addCaculatorTest {
    private addCaculator addcaculator;
    @BeforeEach
    void setUp(){
        addcaculator = new addCaculator();
    }
    @Test
    void Test1(){
        int[] numbers ={3,3,3};
        assertEquals(9,addcaculator.addCount(numbers));
    }
    @Test
    void Test2(){
        int[] numbers ={999,1000};
        assertEquals(1999,addcaculator.addCount(numbers));
    }
    @Test
    void Test3(){
        int[] numbers ={1,-100};
        assertEquals(1,addcaculator.addCount(numbers));
    }
    @Test
    void Test4(){
        int[] numbers = {-110,-100};
        assertEquals(0,addcaculator.addCount(numbers));
    }
}
