class Solution {
    public List<Integer> spiralOrder(int[][] arr) {
        List<Integer> ans = new ArrayList<>();
        int rows = arr.length;
        int cols = arr[0].length;
        int sr = 0;
        int er = rows-1;
        int sc = 0;
        int ec = cols-1;

        while( sr<=er && sc<=ec ){
            // start row
            for(int j = sc; j<=ec; j++)
            {
                ans.add(arr[sr][j]);
            }
            sr++;
            if(sr>er || sc>ec) break;
            // End col
            for(int i = sr; i<=er; i++)
            {
                ans.add(arr[i][ec]);
            }
            ec--;
            if(sr>er || sc>ec) break;
            // end row ( reverse )
            for(int j = ec; j>=sc; j--)
            {
                ans.add(arr[er][j]);
            }
            er--;
            if(sr>er || sc>ec) break;
            // start col ( reverse )
            for(int i = er; i>=sr; i--)
            {
                ans.add(arr[i][sc]);
            }
            sc++;


        }
        return ans;
    }
}