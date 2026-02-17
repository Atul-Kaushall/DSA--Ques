class Solution {
    public int firstUniqChar(String s) {
        
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            count[ch - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (count[ch - 'a'] == 1) {
                return i;
            }
        }
        
        return -1;
    }
}
// class Solution {
//     public int firstUniqChar(String s) {
        
//         for (int i = 0; i < s.length(); i++) {
            
//             char current = s.charAt(i);
//             int count = 0;
            
//             for (int j = 0; j < s.length(); j++) {
//                 if (s.charAt(j) == current) {
//                     count++;
//                 }
//             }
//             if (count == 1) {
//                 return i;
//             }
//         }
//         return -1;
//     }
// }
