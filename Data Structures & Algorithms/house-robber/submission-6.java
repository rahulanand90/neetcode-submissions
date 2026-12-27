class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int a = 0;
        int b = nums[0];

        for(int i=2; i<=n; i++){
            int tmp = b;
            b = Math.max(nums[i-1]+a, b);
            a = tmp;
        }

        return b;
    }
}
