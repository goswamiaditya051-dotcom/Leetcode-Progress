class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        // 1. Create a memo table initialized with -1 (meaning "not calculated yet")
        int[][] memo = new int[m][n];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        
        return helper(grid, m - 1, n - 1, memo);
    }

    public int helper(int[][] grid, int i, int j, int[][] memo) {
        if (i < 0 || j < 0) return Integer.MAX_VALUE;
        if (i == 0 && j == 0) return grid[0][0];
        
        // 2. If we already solved this cell, return the saved answer immediately
        if (memo[i][j] != -1) return memo[i][j];
        
        int up = helper(grid, i - 1, j, memo);
        int left = helper(grid, i, j - 1, memo);
        
        // 3. Save the result in memo[i][j] before returning it
        return memo[i][j] = grid[i][j] + Math.min(up, left);
    }
}
