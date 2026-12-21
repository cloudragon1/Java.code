import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public String decodeString(String s) {
        Deque<Object> st = new ArrayDeque<>();
        int num = 0;
        StringBuilder cur = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '[') {
                st.push(num);
                st.push(cur.toString());
                num = 0;
                cur = new StringBuilder();
            } else if (c == ']') {
                String prefix = (String) st.pop();
                int repeat = (int) st.pop();
                StringBuilder tmp = new StringBuilder();
                for (int i = 0; i < repeat; i++) {
                    tmp.append(cur);
                }
                cur = new StringBuilder(prefix).append(tmp);
            }else {
                cur.append(c);
            }
        }
        return cur.toString();
    }
}