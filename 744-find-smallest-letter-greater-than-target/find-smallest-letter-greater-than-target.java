class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int start = 0;
        int end = letters.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if ( letters[mid] > target) {
                end=mid-1; // return index of target
            } else {
                start = mid + 1;
            }
        }
        return letters[start%letters.length]; // target not found
        
    }
}
