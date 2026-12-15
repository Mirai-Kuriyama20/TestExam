import org.example.addCaculator;
import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class addCaculatorTest {
    private addCaculator addcaculator;
    @BeforeEach
    public void setUp(){
        addcaculator = new addCaculator();
    }
    @Test
    public void test1(){
    int[] numbers = {100,111};
    assertEquals(211,addcaculator.addNumber(numbers));
    }
    @Test
    public void test2(){
        int[] numbers = {999,1000};
        assertEquals(1999,addcaculator.addNumber(numbers));
    }
    @Test
    public void test3(){
        int[] numbers = {1001,1000};
        assertEquals(1000,addcaculator.addNumber(numbers));
    }
    @Test
    public void test4(){
        int[] numbers = {-10,1};
        assertEquals(1,addcaculator.addNumber(numbers));
    }
    @Test
    public void test5(){
        int[] numbers = {-100,-10};
        assertEquals(0,addcaculator.addNumber(numbers));
    }
}

