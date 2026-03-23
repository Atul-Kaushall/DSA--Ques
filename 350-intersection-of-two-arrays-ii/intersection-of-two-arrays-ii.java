import java.util.*;

public class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        List<Integer> list = new ArrayList<>();
        for (int num : nums2) {
            list.add(num);
        }
        List<Integer> resultList = new ArrayList<>();
        for (int num : nums1) {
            if (list.contains(num)) {
                resultList.add(num);
                list.remove((Integer) num);
            }
        }
        int[] result = new int[resultList.size()];
        for (int i = 0; i < resultList.size(); i++) {
            result[i] = resultList.get(i);
        }

        return result;
    }
}
