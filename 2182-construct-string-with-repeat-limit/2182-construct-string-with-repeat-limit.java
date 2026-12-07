class Solution {
    public String repeatLimitedString(String s, int repeatLimit) {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char val=s.charAt(i);
            hm.put(val,hm.getOrDefault(val,0)+1);
        }
     
        PriorityQueue<Freq> pq=new PriorityQueue<>((a,b)->b.key-a.key);
        for(char i:hm.keySet()){
            pq.add(new Freq(i,hm.get(i)));
        }
       StringBuilder sb=new StringBuilder();
       while(!pq.isEmpty()){
        Freq temp=pq.poll();
        char word=temp.key;
        int value=temp.val;
        int toBeAdded=Math.min(value,repeatLimit);
        for(int i=0;i<toBeAdded;i++){
            sb.append(word);
        }
        if(value>repeatLimit && !pq.isEmpty()){
            Freq top2=pq.poll();
            char w=top2.key;
            int v=top2.val;
            sb.append(w);
            v--;
            if(v>0){
                pq.add(new Freq(w,v));
            }
            pq.add(new Freq(word,value-repeatLimit));
        }
    }
        return sb.toString();
    }
}
class Freq{
    char key;
    int val;
    Freq(char key,int val){
        this.key=key;
        this.val=val;
    }
}