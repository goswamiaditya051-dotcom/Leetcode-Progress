class Solution {
    public boolean canJump(int[] arr) {
        int maxPos = 0;
        int n = arr.length;
        for(int i = 0; i<n; i++){
            if(i>maxPos) return false;
            maxPos = Math.max(maxPos,i+arr[i]);
        }
        return true;
    }
}