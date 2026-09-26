class Solution {
    static int solve(int n , int i ,  Integer [] dp){
        if(i==n) return 1;
        if(i>n) return 0;
        if(dp[i]!=null) return dp[i];
        int c1 = solve(n,i+1,dp);
        int c2 = solve(n,i+2,dp);
        return dp[i] = c1 + c2;
    }
    public int climbStairs(int n) {
        Integer [] dp = new Integer[n+1];
        return solve(n,0,dp);
    }
}
