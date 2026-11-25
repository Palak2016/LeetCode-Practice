class Solution {
    public int eval(int a,int b, String op){
        if(op.equals("+")) return a+b;
        if(op.equals("-")) return a-b;
        if(op.equals("*")) return a*b;
        if(op.equals("/")) return a/b;
        return 0;
    }
    public int evalRPN(String[] tokens) {
        int n=tokens.length;
        Stack<Integer> st=new Stack<>();
        for(String token:tokens){
            if(token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")){
                int n1=st.pop();
                int n2=st.pop();
                int val=eval(n2,n1,token);
                st.push(val);
            }
            else{
                st.push(Integer.parseInt(token));
            }
            
        }
        return st.peek();
    }
}