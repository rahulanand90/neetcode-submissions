class Solution {
    private int helper(int[] nums, int low, int high) {
        int a = 0;
        int b = 0;

        for(int i=low; i<high; i++){
            int tmp = b;
            b = Math.max(nums[i]+a, b);
            a = tmp;
        }

        return b;
    }

    public int rob(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }

        return Math.max(helper(nums, 0, nums.length-1), helper(nums, 1, nums.length));
    }
}
