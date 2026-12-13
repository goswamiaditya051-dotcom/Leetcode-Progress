class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder sb = new StringBuilder(s);
        for(int i = 0; i<sb.length(); i++)
        {
            char ch = sb.charAt(i);
            if(st.size() > 0 && st.peek()==ch)
            {
                st.pop();
            }
            else{
                st.push(ch);
            }
        }

        StringBuilder sv = new StringBuilder();

        while(st.size()>0)
        {
            sv.append(st.pop());
        }
        
        return sv.reverse().toString();

    }
}