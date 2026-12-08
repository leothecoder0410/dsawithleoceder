
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long totalSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;

        int result = 0;

        for (int i = 0; i < n; i++) {

            // Calculate prefix sum
            prefixSum += nums[i];

            // Left average
            long leftAvg = prefixSum / (i + 1);

            // Right average
            long rightSum = totalSum - prefixSum;

            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = rightSum / (n - i - 1);
            }

            // Calculate average difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Update minimum difference
            if (diff < minDiff) {
                minDiff = diff;
                result = i;
            }
        }

        return result;
    }
}
