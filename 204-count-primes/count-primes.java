class Solution {
    public int countPrimes(int n) {
        int count = 0;

        int[] arr = sieve(n);

        for (int i = 0; i <n; i++) {
            if (arr[i] == 1)
                count++;
        }
        return count;

    }

    public int[] sieve(int n) {

        int[] arr = new int[n + 1];
        if(arr.length < 2) return arr;
        Arrays.fill(arr, 1); // 1 means prime
        arr[0] = 0; // 0 means composite
        arr[1] = 0;
        for (int i = 2; i < Math.sqrt(n); i++) {
            if (arr[i] == 1) // i is prime 
                for (int j = i * i; j <= n; j += i) {
                    arr[j] = 0; // Composite
                }
        }
        return arr;
    }
}