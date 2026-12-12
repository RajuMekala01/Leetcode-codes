class Solution {
    public long maxProduct(int[] nums) {
        long largest=Integer.MIN_VALUE;
        long slargest=Integer.MIN_VALUE;
        long ans=0;
        for(int i=0;i<nums.length;i++){
            long val=Math.abs((long)nums[i]);
            if(val>=largest){
                slargest=largest;
                largest=val;
            }else if(val>slargest){
                slargest=val;
            }
        }
        ans=largest*slargest*(100000L);
        
        return ans;
    }
}