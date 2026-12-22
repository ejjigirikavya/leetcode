class Solution {
    public int minDeletion(String s, int k) {
       
        int[] freq=new int[s.length()];
        int index=0;
        for(int i=0;i<s.length();i++){
        int count=0;
        boolean ac=false;
        for(int j=0;j<i;j++){
            if(s.charAt(i)==s.charAt(j)){
               ac=true;
               break;
            }
        }
        if(!ac){
            for(int j=0;j<s.length();j++){
                if(s.charAt(i)==s.charAt(j))
                count++;
            }
        }
            freq[index]=count;
            index++;
        
        } 
        Arrays.sort(freq);
        int delete=0;
        for(int i=0;i<index-k;i++){
            delete+=freq[i];
        }
     return delete;
    }
}