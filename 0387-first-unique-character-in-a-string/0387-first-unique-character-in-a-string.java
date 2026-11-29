class Solution {
    public int firstUniqChar(String s) {
      Map<Character,Integer> hm=new LinkedHashMap<>();
      for(int i=0;i<s.length();i++){
        char val=s.charAt(i);
        hm.put(val,hm.getOrDefault(val,0)+1);
      }  
      for(Character i:hm.keySet()){
        if(hm.get(i)==1){
          return s.indexOf(i);
        }
      }
      return -1;
    }
}