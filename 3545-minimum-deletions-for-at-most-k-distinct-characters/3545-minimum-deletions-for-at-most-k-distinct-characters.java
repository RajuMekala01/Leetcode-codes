class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        List<Integer> ls=new ArrayList<>();
        for(char i:hm.keySet()){
            int val=hm.get(i);
            ls.add(val);
        }
        if((hm.size()-k)<=0){
            return 0;
        }
        Collections.sort(ls);
        int ans=0;
        while(ls.size()!=k){
            ans+=ls.remove(0);
        }
        return ans;
    }
}