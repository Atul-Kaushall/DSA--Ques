class Solution {
    int dp[][][];
    int solve(int curr, int prev, int k, int[] nums){
    if(curr == nums.length){
        return 0;
    }
    if(dp[curr][prev+1][k] != -1){    
        return dp[curr][prev+1][k];
    }
    int notTake = solve(curr+1, prev ,k ,nums);
    int take = 1;
    if(prev == -1){
        take += solve(curr+1, curr, k, nums);
    }
    else if(nums[curr] == nums[prev]){
        take += solve(curr+1, curr, k, nums);
    }
    else if(k > 0){
        take += solve(curr+1,curr, k-1, nums);
    }else{
        take = 0;
    }
        return dp[curr][prev+1][k] = Math.max(take, notTake);
    }
    public int maximumLength(int[] nums, int k) {
        int n = nums.length;
        dp = new int[n][n+1][k+1];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<=n; j++){
                java.util.Arrays.fill(dp[i][j], -1);
            }
        }
        return solve(0,-1,k,nums);
    }
}
