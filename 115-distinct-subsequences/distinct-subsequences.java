class Solution {
    int helper(int i,int p, String s, String t,int[][]dp){
        if(p>= t.length()){
            return 1;
        }
        if(i >= s.length())return 0;

        if(dp[i][p] != -1){
            return dp[i][p];
        }
        int ans = 0;
        if(s.charAt(i) == t.charAt(p)){
            int a = helper(i+1,p+1,s,t,dp);
            int b = helper(i+1,p,s,t,dp);



            ans = a+b;
        }
        else{
            int a = helper(i+1,p,s,t,dp);
            ans =a;
        }
        return dp[i][p] = ans;
    }
    public int numDistinct(String s, String t) {
        int[][] dp = new int[s.length()+1][t.length()+1];

        for(int i = 0; i < dp.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return helper(0,0,s,t,dp);
    }
}
