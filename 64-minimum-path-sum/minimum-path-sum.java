
class Solution {

    int[][] t;

    int solve(int[][] grid,int i,int j, int m, int n) {
        if (i== m-1 && j == n-1) {
            return grid[i][j];
        }

        if (t[i][j] != -1) {
            return t[i][j];
        }
        if (i ==m - 1) {
            return t[i][j] = grid[i][j]
                    + solve(grid, i, j + 1, m, n);
        }

        if (j ==n - 1) {
            return t[i][j] = grid[i][j]
                    + solve(grid, i + 1, j, m, n);
        }
        return t[i][j] = grid[i][j] + Math.min(
                solve(grid, i + 1, j, m, n),
                solve(grid, i, j + 1, m, n)
        );
    }

    public int minPathSum(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        t =new int[m][n];
        for (int i = 0; i < m; i++) {

            java.util.Arrays.fill(t[i], -1);
        }return solve(grid, 0, 0, m, n);
    }
}
