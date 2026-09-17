class Solution {
    public int[][] cyclicShift(int n, int[][] grid, int[] rowShift, int[] colShift) {
        int[][] afterRShift=new int[n][n];
        for(int i=0;i<n;i++){
            int shift=rowShift[i]%n;
                for(int j=0;j<n;j++){
                    int newCol=(j-shift+n)%n;
                    afterRShift[i][newCol]=grid[i][j];
                }
            }
            int[][] result=new int[n][n];
            for(int j=0;j<n;j++){
                int shift=colShift[j]%n;

                for(int i=0;i<n;i++){
                int newRow=(i-shift+n)%n;
                result[newRow][j]=afterRShift[i][j];
                }
            }
            return result;
        }
        
    }
