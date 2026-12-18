class Solution {
    public String categorizeBox(int length, int width, int height, int mass) {
       long volume=(long)height*length*width;
       boolean bulky = height >= 10000 || length >= 10000 ||
                        width >= 10000 || volume >= 1000000000;
        boolean heavy = mass >= 100;
        if (bulky && heavy) {
            return "Both";
        }
        else if (bulky) {
            return "Bulky";
        }
        else if (heavy) {
            return "Heavy";
        }
        else {
            return "Neither";
        }
    }
}