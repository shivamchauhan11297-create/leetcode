
class Solution {
    public String replaceDigits(String s) {

        StringBuilder result = new StringBuilder(s);

        for (int i = 1; i < s.length(); i += 2) {

            int shift = s.charAt(i) - '0';

            char newChar = (char)(s.charAt(i - 1) + shift);

            result.setCharAt(i, newChar);
        }

        return result.toString();
    }
}
