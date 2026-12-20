class Solution {
    public void setZeroes(int[][] arr) {
        int m = arr.length;
        int n = arr[0].length;

        boolean[] rows = new boolean[m];
        boolean[] cols = new boolean[n];

        // Traverse in the array 

        for(int i = 0; i<m; i++)
        {
            for(int j = 0; j<n; j++)
            {
                if(arr[i][j]==0)
                {
                    rows[i] = true;
                    cols[j] = true;
                }
            }
        }
        for(int i = 0; i<m; i++)
        {
            for(int j = 0; j<n; j++)
            {
                if(rows[i]==true)
                {
                    arr[i][j] = 0;
                }
            }
        }

        for(int i = 0; i<m; i++)
        {
            for(int j = 0; j<n; j++)
            {
                if(cols[j]==true)
                {
                    arr[i][j] = 0;
                }
            }
        }

    }
}