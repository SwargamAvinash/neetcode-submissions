class Solution {
    public String gcdOfStrings(String str1, String str2) {
        /* This solution is based on the idea that
           1. If there is a gcd string exists then the length of both the strings 
              will be the multiples of gcd of the numbers.
        */

        // Interesting find is that if a gcd string exists then the below should always be true.
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }

        int g = gcd(str1.length(), str2.length());
        return str1.substring(0,g);
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}