public class kadanes {
    public static void main(String[] args) {
        int[] arr = {2, -2, 5, 3,2, -6, -4};
        int currentSum = 0;
        int maxSum = arr[0];
        for (int i = 0; i < arr.length; i++) {
            currentSum = currentSum + arr[i];
            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
            if (currentSum < 0) {
                currentSum = 0;
            }
        }
        System.out.println(maxSum);
    }
}
// Timecomplexity -O(n)
// Spacecomplexity -O(1)

