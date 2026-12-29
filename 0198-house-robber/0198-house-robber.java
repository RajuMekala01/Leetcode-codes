class Solution {
    public static int rec(int[] nums,int n,int i,int free,int[][] dp){
        if(i==n){
            return 0;
        }
        if(dp[i][free]!=-1){
            return dp[i][free];
        }
        if(free==0){
            return dp[i][free]=rec(nums,n,i+1,1,dp);
        }
        int a=nums[i]+rec(nums,n,i+1,0,dp);
        int b=rec(nums,n,i+1,1,dp);
        int ans=Math.max(a,b);
        return dp[i][free]=ans;
    }
    public int rob(int[] nums) {
       int n=nums.length;
       int[][] dp=new int[n][2];
       for(int i=0;i<dp.length;i++){
        for(int j=0;j<dp[i].length;j++){
            dp[i][j]=-1;
        }
       }
       return rec(nums,n,0,1,dp);
    }
}