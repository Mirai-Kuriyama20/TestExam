import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert
import org.example.addCount;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class addCountTest {
    private addCount addcount;
    @BeforeEach
    void setUp() {
        addcount = new addCount();
    }
    @Test
    public void Test1(){
        int[] numbers = {500,501};
        assertEquals(1001,addcount.add(numbers));
    }
    @Test
    public void Test2(){
        int[] numbers = {1000,1001};
        assertEquals(1000,addcount.add(numbers));
    }
    @Test
    public void Test3(){
        int[] numbers = {0,-1};
        assertEquals(0,addcount.add(numbers));
    }
    @Test
    public void Test4(){
        int[] numbers = {-100,-21};
        assertEquals(0,addcount.add(numbers));
    }
}
