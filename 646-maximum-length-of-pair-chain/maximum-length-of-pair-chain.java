class Solution {
    int dp[][];
    public int fun(int i, int prev, int[][] pairs) {
        if(i == pairs.length){
            return 0;
        }
        if(dp[i][prev+1] != -1){
            return dp[i][prev +1];
        }
        int skip = fun(i+1, prev,pairs);
        int take = 0;
        if(prev == -1 || pairs[prev][1]<pairs[i][0]){
            take = 1+fun(i+1,i, pairs);
        }
        return dp[i][prev+1] = Math.max(take,skip); 
    }
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, (a,b) -> a[0]-b[0]);
        dp = new int[pairs.length][pairs.length+1];
        for(int i = 0; i<pairs.length; i++){
            Arrays.fill(dp[i], -1);
        }
        return fun(0, -1, pairs);
    }
}
