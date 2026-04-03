import java.util.HashMap;

public class LongestSubarraySumK {
    public static void main(String[] args) {

        int[] arr = {1, 0, 1, 2, 1, 0, 1, 2, 0};
        int k = 3;

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            // Case 1: if sum itself equals k
            if (sum == k) {
                maxLength = i + 1;
            }

            // Case 2: if (sum - k) exists
            if (map.containsKey(sum - k)) {
                int length = i - map.get(sum - k);
                maxLength = Math.max(maxLength, length);
            }

            // Store only first occurrence
            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        System.out.println("Longest Length = " + maxLength);
    }
}