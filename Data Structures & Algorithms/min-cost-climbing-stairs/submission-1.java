class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int a = 0;
        int b = cost[0];

        for(int i=1; i<n; i++){
            int tmp = b;
            b = cost[i] + Math.min(b, a);
            a = tmp;
        }

        return Math.min(a, b);
    }
}
