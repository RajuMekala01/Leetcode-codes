class Solution {
    public int secondHighest(String s) {
        Set<Integer> hs=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>=48 && ch<=57)
            hs.add((int)ch-48);
        }
        System.out.println(hs);
        int[] res=new int[hs.size()];
        int idx=0;
        for(int i:hs){
            res[idx++]=i;
        }
        if(res.length>1){
            return res[res.length-2];
        }
       return -1;
    }
}