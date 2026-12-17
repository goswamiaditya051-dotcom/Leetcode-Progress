class Solution {
    public int diagonalSum(int[][] arr) {
        int m = arr.length;
        int n = arr[0].length;

        int sum = 0;
        if (m % 2 != 0) {

            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (i == j) {
                        sum = sum + arr[i][j];
                    }
                    if (i + j == n-1 && i-j!=0) {
                        sum = sum + arr[i][j];
                    }
                }
            }
            return sum;
        }
        else{
            

            for(int i = 0; i<m; i++)
            {
                for(int j = 0; j<n; j++)
                {
                    if(i+j==m-1)
                    {
                        sum = sum + arr[i][j];
                    }
                    if(i==j)
                    {
                        sum = sum + arr[i][j];
                    }
                }
            }

            return sum;

        }
    }
}