class Solution {
    public int maxFreqSum(String s) {
        HashMap<Character,Integer> hm=new HashMap<>();
        int vowel=0;
        int conso=0;
        for(int i=0;i<s.length();i++){
            char val=s.charAt(i);
            hm.put(val,hm.getOrDefault(val,0)+1);
        }
        for(char i:hm.keySet()){
            
            if(i=='a' || i=='e' || i=='i' || i=='o' || i=='u'){
                int num=hm.get(i);
                vowel=Math.max(vowel,num);
            }else{
                 int num=hm.get(i);
                conso=Math.max(conso,num);
            }
            
        }
        return vowel+conso;
    }
}