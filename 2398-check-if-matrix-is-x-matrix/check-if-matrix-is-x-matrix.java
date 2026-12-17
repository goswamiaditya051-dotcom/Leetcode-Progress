class Solution {
    public boolean checkXMatrix(int[][] arr) {
        
        int m = arr.length;
        int n = arr[0].length;

        for(int i = 0; i<m; i++)
        {
            for(int j = 0; j<n; j++)
            {
                if(i==j)
                {
                    if(arr[i][j]==0)
                    {
                        return false;
                    }
                }
                
            }
        }
        

        for(int i = 0; i<m; i++)
        {
            for(int j = 0; j<n; j++)
            {
                if(i+j==m-1)
                {
                    if(arr[i][j]==0)
                    {
                        return false;
                    }
                }
                
            }
        }

        for(int i = 0; i<m; i++)
        {
            for(int j = 0; j<n; j++)
            {
                if(i+j==m-1)
                {
                    continue;
                }
                if(i==j)
                {
                    continue;
                }
                if(arr[i][j]!=0)
                {
                    return false;
                }
            }
        }

        return true;
    }
}