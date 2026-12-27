class Solution {  
    public static int rec(int i,int n,int[] dp){
        if(i==n){
            return 1;
        }
        if(i>n){
            return 0;
        }
        if(dp[i]!=0){
            return dp[i];
        }
        int a=rec(i+1,n,dp);
        int b=rec(i+2,n,dp);
        int ans=a+b;
        dp[i]=ans;
        return ans;
    }
    public int climbStairs(int n) {
       int[] dp=new int[n];
       int ans= rec(0,n,dp);
       return ans;

    }
}