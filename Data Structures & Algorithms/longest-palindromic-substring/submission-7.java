class Solution {
    Boolean[][] dp;

    private int expand(String s, int left, int right){
        if(left<0 || right>=s.length()){
            return 0;
        }

        if(s.charAt(left)==s.charAt(right)){
            if(left==right){
                return 1 + expand(s, left-1, right+1);
            }
            return 2 + expand(s, left-1, right+1);
        }
        
        return 0;
    }

    private boolean isPal(String s, int i, int j) {
        if(i>=j){
            return true;
        }

        if(dp[i][j]!=null){
            return dp[i][j];
        }

        if(s.charAt(i)!=s.charAt(j)){
            return dp[i][j] = false;
        }

        return dp[i][j] = isPal(s, i+1, j-1);
    }

    public String longestPalindrome(String s) {
        int n = s.length();
        int a = 0;

        int bestStart = 0;
        int bestLen = 0;

        for(int i=0; i<=n; i++){
            
            int x = expand(s, i, i);
            int y = expand(s, i, i+1);

            int len = Math.max(x, y);
            
            if(len>bestLen){
                bestStart = i - (len-1)/2;
                bestLen = len;
            }
        }

        if(bestLen%2==0){
            return s.substring(bestStart, bestStart+bestLen);
        } else {
            return s.substring(bestStart, bestStart+bestLen);
        }
        
    }

    // public String longestPalindrome(String s) {
    //     int n = s.length();
    //     int len = n;
    //     dp = new Boolean[n][n];

    //     while(len > 0){
    //         for(int i=0; i<=n-len; i++){
    //             if(isPal(s, i, i+len-1)){
    //                 return s.substring(i, i+len);
    //             }
    //         }
    //         len--;
    //     }

    //     return s;
    // }
}
