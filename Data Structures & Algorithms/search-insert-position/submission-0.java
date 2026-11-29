class Solution {
    public int searchInsert(int[] nums, int target) {
        int lo = 0;
        int n = nums.length;
        int hi = n;

        while(lo<hi){
            int mid = lo + (hi-lo)/2;
            if(target <= nums[mid]){
                hi = mid;
            } else {
                lo = mid+1;
            }
        }
        
        return hi;
    }
}