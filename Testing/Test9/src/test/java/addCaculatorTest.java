import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert

import org.example.addCaculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class addCaculatorTest {
    private addCaculator addcaulator;
    @BeforeEach
    void setUp(){
        addcaulator = new addCaculator();
    }
    @Test
    void test1(){
        int[] numbers= {123,222};
        assertEquals(345,addcaulator.add(numbers));
    }
    @Test
    void test2(){
        int[] numbers= {1000,1001};
        assertEquals(1000,addcaulator.add(numbers));
    }
    @Test
    void test3(){
        int[] numbers ={1,-1};
        assertEquals(1,addcaulator.add(numbers));
    }
    @Test
    void test4(){
        int[] numbers={-100,-200};
        assertEquals(0,addcaulator.add(numbers));
    }
}
