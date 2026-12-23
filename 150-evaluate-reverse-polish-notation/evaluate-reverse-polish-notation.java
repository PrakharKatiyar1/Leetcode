class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < tokens.length; i++){
            String x = tokens[i];
            if(x.equals("+")){
                int a = st.pop();
                int b = st.pop();
                st.add(b + a);
            }
            else if(x.equals("-")){
                int a = st.pop();
                int b = st.pop();
                st.add(b - a);
            }
            else if(x.equals("*")){
                int a = st.pop();
                int b = st.pop();
                st.add(b * a);
            }
            else if(x.equals("/")){
                int a = st.pop();
                int b = st.pop();
                st.add(b / a);
            }
            else st.add(Integer.parseInt(x));
        } 
        return st.pop();
    }
}