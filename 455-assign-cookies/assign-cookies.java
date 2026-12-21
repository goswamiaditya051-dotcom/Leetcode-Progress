class Solution {
    public int findContentChildren(int[] greed, int[] cookie) {
        Arrays.sort(greed);
        Arrays.sort(cookie);
        
        int i = 0;
        int j = 0;
        
        while(j<greed.length && i<cookie.length) // Cookies length
        {
            if(greed[j]<=cookie[i])
            {
                i++;
                j++;
            }
            else{
                i++;
            }
        }
        
        return j;
        
    }
}