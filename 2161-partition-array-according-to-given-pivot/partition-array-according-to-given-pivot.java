import java.util.*;

class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        List<Integer> less = new ArrayList<>();
        List<Integer> equal = new ArrayList<>();
        List<Integer> greater = new ArrayList<>();
        for (int num : nums) {
            if (num < pivot) {
                less.add(num);
            } else if (num == pivot) {
                equal.add(num);
            } else {
                greater.add(num);
            }
        }
        int[] result = new int[nums.length];
        int index = 0;
for (int i = 0; i < less.size(); i++) {
    result[index] = less.get(i);
    index = index + 1;
}
for (int i = 0; i < equal.size(); i++) {
    result[index] = equal.get(i);
    index = index + 1;
}
for (int i = 0; i < greater.size(); i++) {
    result[index] = greater.get(i);
    index = index + 1;
}

        
        return result;
    }
}
