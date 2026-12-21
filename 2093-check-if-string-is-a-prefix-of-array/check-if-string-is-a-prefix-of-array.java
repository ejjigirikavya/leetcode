class Solution {
    public boolean isPrefixString(String s, String[] words) {
      String nw="";
      for(int i=0;i<words.length;i++){
        nw+=words[i]; 
      if(nw.equals(s)){
        return true;
      }
      if(nw.length()>=s.length()){
        return false;
      }
      }
      return false;
    }
}