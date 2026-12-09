class Solution {
    public int calPoints(String[] op) {
        Stack<Integer> st=new Stack();
        int n=op.length;
        for(int i=0;i<n;i++){
            if(op[i].equals("+")){
                int x=st.pop();
                int s=x+st.peek();
                st.push(x);
                st.push(s);
            } else if(op[i].equals("D")){
                int x=st.peek();
                st.push(x*2);
            } else if(op[i].equals("C")) st.pop();
            else{
                int x=Integer.parseInt(op[i]);
                st.push(x);
            }
        }
        int s=0;
        for(int x:st) s+=x;
        return s;
    }
}