class Solution {
    public String frequencySort(String s) {
      HashMap<Character,Integer> hm=new HashMap<>();
      for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        hm.put(ch,hm.getOrDefault(ch,0)+1);
      } 
      PriorityQueue<Freq> q=new PriorityQueue<>((a,b)->b.val-a.val);
      for(char i:hm.keySet()){
        q.add(new Freq(i,hm.get(i)));
      }
      
      StringBuilder sb=new StringBuilder();
        while(!q.isEmpty()){
            Freq temp=q.poll();
            char word=temp.key;
            int times=temp.val;
            for(int i=0;i<times;i++){
                sb.append(word);
            }
        }
    return  sb.toString();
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

