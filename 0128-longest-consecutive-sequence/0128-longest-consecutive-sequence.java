
import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        // Step 1: Add all elements into HashSet
        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        // Step 2: Traverse the set
        for (int num : set) {

            // Check whether num is the starting element
            if (!set.contains(num - 1)) {

                int count = 1;
                int x = num;

                // Step 3: Find consecutive numbers
                while (set.contains(x + 1)) {
                    x++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}
