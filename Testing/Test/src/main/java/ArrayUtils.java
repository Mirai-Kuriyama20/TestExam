
public class ArrayUtils {
    public int sumInRange(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            if (num >= 1 && num <= 1000) {
                sum += num;
            }
        }
        return sum;
    }
}
