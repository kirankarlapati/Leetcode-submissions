class Solution {
    public int evalRPN(String[] t) {
        Stack<Integer> st=new Stack<>();
        int n=t.length;
        for(int i=0;i<n;i++){
            if(t[i].equals("+")){
                int x=st.pop();
                int y=st.pop();
                // st.push(x);
                st.push(x+y);
            } else if(t[i].equals("-")){
                int x=st.pop();
                int y=st.pop();
                // st.push(x);
                st.push(y-x);
            } else if(t[i].equals("*")){
                int x=st.pop();
                int y=st.pop();
                // st.push(x);
                st.push(x*y);
            } else if(t[i].equals("/")){
                int x=st.pop();
                int y=st.pop();
                // st.push(x);
                st.push(y/x);
            } else st.push(Integer.parseInt(t[i]));
        }
        return st.peek();
    }
}