import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        int k = 10;
        int left = 0;

        HashSet<String> seen = new HashSet<>();
        HashSet<String> repeated = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {
            int windowSize = right - left + 1;

            if (windowSize == k) {
                String window = s.substring(left, right + 1);

                if (seen.contains(window)) {
                    repeated.add(window);
                } else {
                    seen.add(window);
                }

                left++;
            }
        }

        return new ArrayList<>(repeated);
    }
}