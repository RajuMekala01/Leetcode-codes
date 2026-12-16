class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int n=nums.length;
        int[] res=new int[n];
        int idx=0;
        for(int i=0;i<n;i++){
            if(nums[i]<pivot){
                res[idx++]=nums[i];
            }
        }
        for(int j=0;j<n;j++){
            if(nums[j]==pivot){
                res[idx++]=nums[j];
            }
        }
         for(int k=0;k<n;k++){
            if(nums[k]>pivot){
                res[idx++]=nums[k];
            }
        }
        return res;
    }
}