class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> al=new ArrayList<>();
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            int val=bulbs.get(i);
            hm.put(val,hm.getOrDefault(val,0)+1);
        }
        for(int i:hm.keySet()){
            if(hm.get(i)%2==1){
                al.add(i);
            }
        }
        Collections.sort(al);
        return al;
    }
}