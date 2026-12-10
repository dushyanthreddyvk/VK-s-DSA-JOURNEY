class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int windowSum = 0;

        // Add the first k elements.
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        int maxSum = windowSum;

        // Slide the window one position at a time.
        for (int right = k; right < nums.length; right++) {
            windowSum += nums[right];     // Add the incoming element.
            windowSum -= nums[right - k]; // Remove the outgoing element.
            maxSum = Math.max(maxSum, windowSum);
        }

        return (double) maxSum / k;
    }
}