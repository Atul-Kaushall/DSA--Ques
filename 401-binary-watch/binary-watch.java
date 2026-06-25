import java.util.*;

class Solution {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> result = new ArrayList<>();
        
        // Loop through all possible times
        for (int h = 0; h < 12; h++) {
            for (int m = 0; m < 60; m++) {
                // Count LEDs lit
                if (Integer.bitCount(h) + Integer.bitCount(m) == turnedOn) {
                    // Format time: hour:minute
                    result.add(String.format("%d:%02d", h, m));
                }
            }
        }
        
        return result;
    }
}
