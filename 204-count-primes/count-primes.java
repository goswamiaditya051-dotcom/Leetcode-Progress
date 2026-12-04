class Solution {
    public int countPrimes(int n) {
        if(n==0 || n==1 ) return 0;
        int count = 0;
        int []arr = sieve(n);

        for(int i = 0; i<arr.length-1; i++)
        {
            if(arr[i]==1) count++;
        }

        return count;

    }
    public int[] sieve(int n){
        int []sieve = new int[n+1];
        Arrays.fill(sieve,1);
        sieve[0] = 0;
        sieve[1] = 0;

        for(int i = 0; i<=Math.sqrt(n); i++)
        {
            if(sieve[i]==1)
            {
                for(int j = i*i; j<=n; j+=i)
                {
                    sieve[j] = 0;
                }
            }
        }

        return sieve;

    }
}