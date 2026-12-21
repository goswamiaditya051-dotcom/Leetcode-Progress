class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int sum = 0;
        Arrays.sort(people);
        int n = people.length;
        int count = 0;
        int i = 0;
        int j = n-1;

        while(i<=j)
        {
           if(people[i] + people[j] <= limit ){
            i++;
            j--;
           }
           else if(people[i] + people [j] > limit ){
                j--;
           }
           count++;
        }
        if(count==0) return people.length;
        return count;
    }
}