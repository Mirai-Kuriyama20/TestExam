import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert

import org.example.addCaculator;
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
    int[] numbers = {501,500};
    assertEquals(1001, addcaculator.add(numbers));
}
@Test
    public void test2(){
    int[] numbers = {1000,1001};
    assertEquals(1000,addcaculator.add(numbers));
}
@Test
    public void test3(){
    int[] numbers = {-10,1};
    assertEquals(1,addcaculator.add(numbers));
}
@Test
    public void test4(){
    int[] numbers = {-100,-101};
    assertEquals(0,addcaculator.add(numbers));
}
}
