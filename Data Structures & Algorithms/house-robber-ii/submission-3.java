class Solution {
    private int helper(int[] nums, int low, int high) {
        int a = 0;
        int b = nums[low];

        for(int i=low+2; i<=high; i++){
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

        return Math.max(helper(nums, 0, nums.length-1), helper(nums, 1, nums.length));
    }
}
