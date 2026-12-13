class Solution {
    public int evalRPN(String[] s) {
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i<s.length; i++)
        {
            if(isOperator(s[i]))
            {
                int top = st.pop();
                int bottom = st.pop();
                int value = evaluate( bottom , s[i] , top );
                st.push(value); 
            }
            else{
                // String stb = s[i];
                st.push(Integer.parseInt(s[i]));
            }
        }
        return st.peek();
    }
    private boolean isOperator(String s){
        if( s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/") || s.equals("^") ) 
        {
            return true;
        }
        else{
            return false;
        }
    }
    private int evaluate(int a , String op , int b){
    if(op.equals("+")) return a + b;
    else if(op.equals("-")) return a - b;
    else if(op.equals("*")) return a * b;
    else if(op.equals("/")) return a / b;
    return (int)Math.pow(a,b);
    }
}