class Solution {
    public String resultingString(String s) {
      Stack<Character> st=new Stack<>();
        int n=s.length();
       for(int i=0;i<n;i++){
         char val=s.charAt(i);
        if(!st.isEmpty()){
            char top=st.peek();
            if(Math.abs(top-val)==1 || Math.abs(top-val)==25){
                st.pop();
            }else{
                st.push(val);
            }
        }else{
            st.push(val);
        }
       }
       StringBuilder sb=new StringBuilder();
       for(Character i:st){
        sb=sb.append(i);
       }
       return sb.toString();
    }
}