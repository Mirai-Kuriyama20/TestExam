import org.example.addCaculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CaculatorTest
{
  private addCaculator addcaculator;
  @BeforeEach
    void setUp(){
   addcaculator = new addCaculator();
  }
  @Test
    void Test1(){
      int[] numbers ={3,3,3};
      assertEquals(9,addcaculator.addNumbers(numbers));
  }
  @Test
    void Test2(){
    int [] numbers = {4,11,12};
    assertEquals(27,addcaculator.addNumbers(numbers));
  }
  @Test
    void Test3(){
      int [] numbers = {1000,1001};
      assertEquals(1000,addcaculator.addNumbers(numbers));
  }
  @Test
    void Test4(){
      int[] numbers = {0,1};
      assertEquals(1,addcaculator.addNumbers(numbers));
  }
  @Test
    void Test5(){
      int[] number = {-30,1};
      assertEquals(1,addcaculator.addNumbers(number));
  }
}
