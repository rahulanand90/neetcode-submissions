class Solution {
    public int mySqrt(int x) {
        if(x==0 || x==1){
            return x;
        }

        int lo = 1;
        int hi = x;

        while(lo<hi){
            int mid = lo + (hi-lo)/2;
            if(mid > x/mid){
                hi = mid;
            } else {
                lo = mid+1;
            }
        }

        return hi-1;
    }

    
}

// 1, 2

// 1 2 3 4 5 6 7 8 9 10 11 12 13
// T T T F F F F F F F F F F 