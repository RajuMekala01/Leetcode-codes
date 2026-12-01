class Solution {
    public int maxProduct(int[] nums) {
       int maxEnd = nums[0];
        int minEnd = nums[0];
        int ans = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int n = nums[i];
            if (n < 0) {
                int tmp = maxEnd;
                maxEnd = minEnd;
                minEnd = tmp;
            }
            maxEnd = Math.max(n, maxEnd * n);
            minEnd = Math.min(n, minEnd * n);
            ans = Math.max(ans, maxEnd);
        }
        return ans;
    }
}