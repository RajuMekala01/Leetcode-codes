class Solution {
    public int minPartitions(String n) {
    int len=n.length();
    int ans=Integer.MIN_VALUE;
    char[] res=n.toCharArray();
    
    for(int i=0;i<len;i++){

        ans=Math.max(ans,res[i]);
    }

    return ans-48;
    }
}