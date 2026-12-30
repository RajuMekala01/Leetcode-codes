class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> hm=new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
            hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
        }
     
        int cnt=0;
        for(String s:hm.keySet()){
            if(hm.get(s)==1){
               cnt++;
               if(cnt==k){
                return s;
               }
            }       
        }
      return "";
    }
}