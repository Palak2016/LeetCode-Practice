class Solution {
    public int[] dailyTemperatures(int[] temp) {
        int n=temp.length;
        Stack<Integer> st=new Stack<>();
        int prev=0;
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && temp[st.peek()]<temp[i]){
                prev=st.pop();
                res[prev]=i-prev;           
            }
            st.push(i);
        }
        return res;
    }
}