import org.example.addCaculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert
import org.junit.jupiter.api.Test;
public class addCaculatorTest {
    private addCaculator addcaculator;
    @BeforeEach
    public void setUp(){
    addcaculator = new addCaculator();
    }
    @Test
    public void test1(){
        int[] numbers = {4,4,4};
     assertEquals(12,addcaculator.addCaculator(numbers));
    }
    @Test
    public void test2(){
        int[] numbers = {6,6,6};
        assertEquals(18,addcaculator.addCaculator(numbers));
    }
    @Test
    public void test3(){
        int[] numbers = {1000,1001};
        assertEquals(1000,addcaculator.addCaculator(numbers));
    }
    @Test
    public void test4(){
        int[] numbers = {0,-1};
        assertEquals(0,addcaculator.addCaculator(numbers));
    }
    @Test
    public void test5(){
        int[] numbers = {-10,-22};
        assertEquals(0,addcaculator.addCaculator(numbers));
    }
}
