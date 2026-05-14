/*
 * Template: Sliding Window
 * Use when: Finding subarrays/substrings with specific properties
 */
public class SlidingWindowTemplate {
    public static int slidingWindow(int[] arr, int k) {
        if (arr.length < k) return -1;

        // Calculate sum of first window
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int maxSum = windowSum;

        // Slide the window
        for (int i = k; i < arr.length; i++) {
            windowSum = windowSum - arr[i - k] + arr[i];
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }
}
