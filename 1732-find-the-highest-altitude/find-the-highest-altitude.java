class Solution {
    public int largestAltitude(int[] gain) {
        int curr = 0, max = 0;

        for(int g : gain) {
            //for(int i = 0; i < gain.length; i++) {
            //int g = gain[i];
            curr += g;
            max = Math.max(max, curr);
        }
        return max;
    }
}
