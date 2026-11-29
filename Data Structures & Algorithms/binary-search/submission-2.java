class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int lo = 0;
        int hi = n-1;

        while(lo<hi){
            int mid = lo + (hi-lo)/2;
            if(target <= nums[mid]){
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return nums[hi]==target ? hi : -1;
    }
}
