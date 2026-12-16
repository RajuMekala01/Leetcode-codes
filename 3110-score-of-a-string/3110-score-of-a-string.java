class Solution {
    public int scoreOfString(String s) {
        int ans=0;
        int start=0;
        for(int i=1;i<s.length();i++){
            ans+=Math.abs(s.charAt(start++)-s.charAt(i));
        }
        return ans;
    }
}