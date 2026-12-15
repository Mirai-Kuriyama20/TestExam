import org.example.addCaculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert
import org.junit.jupiter.api.Test;
public class addCaculatorTest {
    private addCaculator addcaculator;
    @BeforeEach
    public void setup(){
        addcaculator = new addCaculator();
    }
    @Test
    public void test1(){
        int[] numbers = {501,502};
        assertEquals(1003,addcaculator.add(numbers));
    }
    @Test
    public void test2(){
        int[] numbers = {1000,1001};
        assertEquals(1000,addcaculator.add(numbers));
    }
    @Test
    public void test3(){
        int[] numbers = {1,-1};
        assertEquals(1,addcaculator.add(numbers));
    }
    @Test
    public void test4(){
        int[] numbers = {};
        assertEquals(0,addcaculator.add(numbers));
    }

}
