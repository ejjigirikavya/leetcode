class Solution {
    public String capitalizeTitle(String title) {
      String[] words = title.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (word.length() < 3) {
                result.append(word.toLowerCase());
            } else {
                result.append(
                    word.substring(0, 1).toUpperCase());
                result.append(
                    word.substring(1).toLowerCase());
            }
            result.append(" ");
        }
        return result.toString().trim();  
    }
}