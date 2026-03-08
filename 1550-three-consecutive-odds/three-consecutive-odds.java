class Solution {
    public boolean threeConsecutiveOdds(int[] arr) {
        int count = 0; // keeps track of consecutive odds

        for (int num : arr) {
            if (num % 2 == 1) { // odd number
                count++;
                if (count == 3) {
                    return true; // found three consecutive odds
                }
            } else {
                count = 0; // reset if even number
            }
        }
        return false; // no three consecutive odds found
    }
}
