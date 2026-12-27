class Solution {
    private int helper(int[] nums, int ind) {
        int n = ind == 0 ? nums.length-1 : nums.length;
        int a = 0;
        int b = nums[ind];

        for(int i=ind+2; i<=n; i++){
            int tmp = b;
            b = Math.max(nums[i-1]+a, b);
            a = tmp;
        }

        return b;
    }

    public int rob(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }

        return Math.max(helper(nums, 0), helper(nums, 1));
    }
}
