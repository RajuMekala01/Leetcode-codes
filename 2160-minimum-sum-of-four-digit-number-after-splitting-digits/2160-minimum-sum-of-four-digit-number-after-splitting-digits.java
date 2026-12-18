class Solution {
    public int minimumSum(int num) {
        int min1=10;
        int min2=10;
        int sum=0;
        while(num!=0){
            int digit=num%10;
            sum+=digit;
            if(digit<min1){
                min2=min1;
                min1=digit;
            }
            else if(digit<min2){
                min2=digit;
            }
            num=num/10;
        }
        int y=min1+min2;
        int x=10*y+sum-y;
        return x;










    //   int[] arr=new int[4];
    //   int idx=0;
    //   while(num>0){
    //     int digit=num%10;
    //     arr[idx]=digit;
    //     idx++;
    //    num=num/10;
    //   }
    //   Arrays.sort(arr);
    // int f=0;
    // f=arr[0];
    // f=f*10+arr[arr.length-1];
    // int sc=0;
    // sc=arr[1];
    // sc=sc*10+arr[2];

    // return f+sc;
    }
}