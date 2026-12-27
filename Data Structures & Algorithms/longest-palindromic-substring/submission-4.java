class Solution {
    Boolean[][] dp;
    private boolean isPal(String s, int i, int j) {
        if(i>=j){
            return true;
        }

        if(s.charAt(i)!=s.charAt(j)){
            return dp[i][j] = false;
        }

        if(dp[i][j]!=null){
            return dp[i][j];
        }

        return dp[i][j] = isPal(s, i+1, j-1);
    }

    public String longestPalindrome(String s) {
        int n = s.length();
        int len = n;
        dp = new Boolean[n+1][n+1];

        while(len > 0){
            for(int i=0; i<=n-len; i++){
                if(isPal(s, i, i+len-1)){
                    return s.substring(i, i+len);
                }
            }
            len--;
        }

        return s;
    }
}
