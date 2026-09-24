class Solution {

    static int[][] dp;

    static int lcs(String word1, String word2, int i, int j) {
        if (i >= word1.length() || j >= word2.length()) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        if (word1.charAt(i) == word2.charAt(j)) {
            dp[i][j] = 1 + lcs(word1, word2, i + 1, j + 1);
        }
        else {
            dp[i][j] = Math.max(
                lcs(word1, word2, i + 1, j),
                lcs(word1, word2, i, j + 1)
            );
        }

        return dp[i][j];
    }

    public int minDistance(String word1, String word2) {

        dp = new int[word1.length()][word2.length()];
        for (int i = 0; i < word1.length(); i++) {
            java.util.Arrays.fill(dp[i], -1);
        }

        int l = lcs(word1, word2, 0, 0);

        return word1.length() + word2.length() - 2 * l;
    }
}
