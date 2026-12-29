class Solution {
    public String reverseWords(String s) {
      String[] words=s.split(" ");
      StringBuilder sb=new StringBuilder();
      for(String ele:words){
        sb.append(new StringBuilder(ele).reverse()).append(" ");
      }  
      return sb.toString().trim();
    }
}