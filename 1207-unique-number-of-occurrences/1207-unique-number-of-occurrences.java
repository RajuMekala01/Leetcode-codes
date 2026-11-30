class Solution {
    public boolean uniqueOccurrences(int[] arr) {
       HashMap<Integer,Integer> hm=new HashMap<>();
       for(int i:arr){
        hm.put(i,hm.getOrDefault(i,0)+1);
       } 
       HashSet<Integer> hs=new HashSet<>();
       boolean isunq=true;
       for(int i:hm.keySet()){
        if(!hs.contains(hm.get(i))){
            hs.add(hm.get(i));
        }else{
            isunq=false;
        }
       }
       return isunq;
    }
}