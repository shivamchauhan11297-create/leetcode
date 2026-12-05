class Solution {
    public String resultingString(String s) {

        char[] stack = new char[s.length()];
        int top = -1;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (top >= 0) {

                char last = stack[top];

                int diff = Math.abs(ch - last);

                // Check consecutive characters
                // Also handle circular alphabet: a and z
                if (diff == 1 || diff == 25) {
                    top--;
                    continue;
                }
            }

            stack[++top] = ch;
        }

        return new String(stack, 0, top + 1);
    }
}