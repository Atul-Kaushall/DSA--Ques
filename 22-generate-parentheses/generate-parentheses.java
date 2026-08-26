import java.util.*;

public class Solution {
    private List<String> ans = new ArrayList<>();

    private void fun(String s, int n, int a, int b) {
        if (a > b) return;
        if (a > n / 2 || b > n / 2) return;

        if (s.length() == n) {
            ans.add(s);
            return;
        }
        fun(s + ")", n, a + 1, b);
        fun(s + "(", n, a, b + 1);
    }

    public List<String> generateParenthesis(int pairs) {
        ans.clear();
        fun("", pairs * 2, 0, 0);
        return ans;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        List<String> result = sol.generateParenthesis(3); 
        System.out.println(result);
    }
}
