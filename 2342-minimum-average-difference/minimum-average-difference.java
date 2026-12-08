class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int ans = 0;
        long min = Long.MAX_VALUE;
        long tot = 0;

        for (int num : nums) {
            tot += num;
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            long leftAvg = sum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : (tot - sum) / (n - i - 1);
            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}