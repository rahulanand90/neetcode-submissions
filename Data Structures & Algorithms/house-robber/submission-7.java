class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int prev1 = 0;
        int prev2 = nums[0];

        for(int i=2; i<=n; i++){
            int tmp = prev2;
            prev2 = Math.max(nums[i-1]+prev1, prev2);
            prev1 = tmp;
        }

        return prev2;
    }
}
