class Solution {
    public int hammingWeight(int n) {
        int res=0;
        while(n>0){
            int val=n%2;
            if(val==1){
                res++;
            }
             n=n/2;
           
        }
        return res;

        // int res=0;
        // while(n>0){
        //     res++;
        //     n=n&(n-1);
        // }
        // return res;
    }
}