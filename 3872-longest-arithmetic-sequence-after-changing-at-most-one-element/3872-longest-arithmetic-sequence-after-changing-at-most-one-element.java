class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] diff = new int[n - 1];
        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }
        int[] left = new int[n - 1];
        int[] right = new int[n - 1];
        left[0] = 1;
        for (int i = 1; i < n - 1; i++) {
            left[i] = (diff[i] == diff[i - 1])
                    ? left[i - 1] + 1 : 1;
        }
        right[n - 2] = 1;
        for (int i = n - 3; i >= 0; i--) {
            right[i] = (diff[i] == diff[i + 1])
                    ? right[i + 1] + 1 : 1;
        }
        int maxRun = 1;
        for (int x : left) {
            maxRun = Math.max(maxRun, x);
        }
        int ans = Math.min(n, maxRun + 2);
        for (int i = 1; i < n - 1; i++) {
            long sum = (long) nums[i - 1] + nums[i + 1];
            if (sum % 2 != 0) {
                continue;
            }
            long d = (nums[i + 1] - (long) nums[i - 1]) / 2;
            int l = 0;
            int r = 0;
            if (i >= 2 && diff[i - 2] == d) {
                l = left[i - 2];
            }
            if (i + 1 < n - 1 && diff[i + 1] == d) {
                r = right[i + 1];
            }
            ans = Math.max(ans, l + r + 3);
        }
        return ans;
    }
}
