class Solution {
    public int reverse(int x) {
    
    int num=Math.abs(x);
     int res=0;
    
      while(num!=0){
        int digit=num%10;
        if(res> (Integer.MAX_VALUE-digit)/10){
            return 0;
        }

        res=(res*10)+digit;
        
        num=num/10;
      }
    if(x<0){
        return -res;
    }
    return res;
    }
}