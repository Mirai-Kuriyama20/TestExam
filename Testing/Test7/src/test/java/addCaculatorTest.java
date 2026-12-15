import org.example.addCaculator;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert
import org.junit.jupiter.api.Test;
public class addCaculatorTest {
    private addCaculator addCaculator;
    @BeforeEach
    void setUp(){
        addCaculator = new addCaculator();
    }
    @Test
    void Test1(){
        int[] numbers = {550,510};
        assertEquals(1060,addCaculator.Sum(numbers));
    }
    @Test
    void Test2(){
        int[] numbers = {1000,1001};
        assertEquals(1000,addCaculator.Sum(numbers));
    }
    @Test
    void Test3(){
        int[] numbers = {1,-1};
        assertEquals(1,addCaculator.Sum(numbers));
    }
    @Test
    void Test4(){
        int[] numbers = {-10,-11};
        assertEquals(0,addCaculator.Sum(numbers));
    }
}
