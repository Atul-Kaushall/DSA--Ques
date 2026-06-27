import java.util.*;

class Solution {
    public int maximumLength(int[] nums) {
        Map<Long, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.merge((long) num, 1, Integer::sum);
        }
        int ans = 0;
        if (count.containsKey(1L)) {
            int c1 = count.get(1L);
            ans = c1 - ((c1 % 2) ^ 1); 
            count.remove(1L);
        }
        for (long x : new HashSet<>(count.keySet())) {
            int length = 0;
            long curr = x;

            while (count.getOrDefault(curr, 0) > 1) {
                length += 2;
                curr = curr * curr;
            }

            if (count.containsKey(curr)) {
                length += 1; 
            } else {
                length -= 1; 
            }

            ans = Math.max(ans, length);
        }

        return ans;
    }
}
