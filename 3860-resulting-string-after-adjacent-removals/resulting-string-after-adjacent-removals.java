class Solution {
    public String resultingString(String s) {
        Stack<Character>st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(st.isEmpty()){
                st.push(ch);
            }
            else{
                char top = st.peek();

                if(Math.abs(top-ch)==1){
                    st.pop();
                }
                else if(Math.abs(top-ch)==25){
                    st.pop();
                }
                else{
                    st.push(ch);
                }
            }
        }
            StringBuilder sb = new StringBuilder();

            for(char x : st){
                sb.append(x);
            }
            return sb.toString();
    }
}