class Solution {
    public String removeOuterParentheses(String s) {
        Stack<Character> stk = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                if (!stk.isEmpty()) {
                    sb.append(ch);
                }
                stk.push(ch);
            } else if (ch == ')') {
                stk.pop();
                if (!stk.isEmpty()) {
                    sb.append(ch);
                }
            }
        }

        return sb.toString();
    }
}