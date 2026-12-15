
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArrayUtilsTest {
    private ArrayUtils arrayUtils;

    @BeforeEach
    void setUp() {
        arrayUtils = new ArrayUtils();
    }

    // 1. Phân vùng tương đương hợp lệ (các phần tử nằm giữa 1 và 1000)
    @Test
    void testSumValidPartition() {
        int[] arr = {10, 200, 500};
        assertEquals(710, arrayUtils.sumInRange(arr));
    }

    // 2. Giá trị biên dưới: 0 (ngoài biên), 1 (tại biên), 2 (cận biên trong)
    @Test
    void testLowerBoundary() {
        int[] arr = {0, 1, 2};
        assertEquals(3, arrayUtils.sumInRange(arr)); // Chỉ cộng 1 + 2 = 3
    }

    // 3. Giá trị biên trên: 999 (cận biên trong), 1000 (tại biên), 1001 (ngoài biên)
    @Test
    void testUpperBoundary() {
        int[] arr = {999, 1000, 1001};
        assertEquals(1999, arrayUtils.sumInRange(arr)); // Chỉ cộng 999 + 1000 = 1999
    }

    // 4. Phân vùng không hợp lệ: Toàn bộ phần tử ngoài khoảng [1, 1000]
    @Test
    void testOutOfRangeValues() {
        int[] arr = {-50, 0, 1001, 5000};
        assertEquals(0, arrayUtils.sumInRange(arr));
    }

}
