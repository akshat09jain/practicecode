package com.example.practiceCode.oct;

import java.util.HashSet;
import java.util.List;

public class LongConsSeq {
    // Function to find the length of the longest consecutive sequence
    public static int longest_consecutive(List<Integer> nums) {
        // Convert the list to a HashSet for O(1) lookup
        HashSet<Integer> set = new HashSet<>(nums);
        int max = 0;

        for (int i : set) {
            int count = 0;
            int left = i;
            if(!set.contains(i-1)) {
                // Count consecutive numbers starting from the current number
                while (set.contains(left)) {
                    left++;
                    count++;
                }

                // Update the maximum sequence length
                max = Math.max(max, count);
            }
        }

        return max;
    }

    public static void main(String[] args) {
        // Test cases
        System.out.println(longest_consecutive(List.of(100, 4, 200, 1, 3, 2)));  // Output: 4
        System.out.println(longest_consecutive(List.of(2, 2, 2, 2)));            // Output: 1
        System.out.println(longest_consecutive(List.of(0, -1)));                 // Output: 2
        System.out.println(longest_consecutive(List.of(10, 5, 12, 3, 55, 11, 4, 13))); // Output: 4
        System.out.println(longest_consecutive(List.of()));                     // Output: 0
        System.out.println(longest_consecutive(List.of(-4, -3, -2, -1, 0, 1))); // Output: 6
    }
}