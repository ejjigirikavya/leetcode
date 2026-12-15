class Solution {
    public int mostFrequentEven(int[] nums) {
      Map<Integer,Integer> mp=new HashMap<>();
      for(int ele:nums){
        if(ele%2==0){
        mp.put(ele,mp.getOrDefault(ele,0)+1);
      }  
      }
      int maxFreq=0;
      int ans=-1;
      for(int key:mp.keySet()){
        int value=mp.get(key);
        if(value>maxFreq){
            maxFreq=value;
            ans=key;
        }
        else if(value==maxFreq){
            if(key<ans){
                ans=key;
            }
        }
      }
     return ans;
    }
}