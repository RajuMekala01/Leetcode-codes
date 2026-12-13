class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>=97 && ch<=122){
                sb.append(ch);
            }else{
             char val=(char) (s.charAt(i-1)+ch-'0');
             sb.append(val);
            }
        }
       
        return sb.toString();
    }
}