class Solution {

    int[] dp;

    int fun(int i, int[] arr, int k) {
        if (i >= arr.length) {
            return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }

        int max = 0;
        int ans = 0;

        for (int j = i; j < arr.length && j < i + k; j++) {
            max = Math.max(max, arr[j]);

            int len = j - i + 1;
            int current = max * len + fun(j + 1, arr, k);

            ans = Math.max(ans, current);
        }

        return dp[i] = ans;
    }

    public int maxSumAfterPartitioning(int[] arr, int k) {

        dp = new int[arr.length];

        Arrays.fill(dp, -1);

        return fun(0, arr, k);
    }
}
