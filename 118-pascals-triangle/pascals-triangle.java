class Solution {
    public List<List<Integer>> generate(int n) {
        List<List<Integer>> list = new ArrayList<>();

        for(int i = 0; i<n; i++)
        {
            List<Integer> a = new ArrayList<>();
            for(int j = 0; j<=i; j++)
            {
                a.add(0);
            }
            list.add(a);
        }

        // Creation of triangle

        for(int i = 0; i<n; i++)
        {
            for(int j = 0; j<=i; j++){
                if(j==0 || j==i) list.get(i).set(j,1);
                else list.get(i).set(j,list.get(i-1).get(j)+list.get(i-1).get(j-1));
            }
        }
        return list;
    }
}