package com.example.practiceCode.sept;

import java.util.List;

public class longestConsecutiveSubsequence {
    public static void main(String[] args) {

        List<Integer> list = List.of(5, 6, 1, 2, 3, 4);
        int longestSize=longest_consecutive_subsequence(list);
        System.out.println(longestSize);
    }

    private static int longest_consecutive_subsequence(List<Integer> list) {
        int n =list.size();
        int maxlen=0;
        for(int i=0;i<n;i++){
            int left=list.get(i);
            int count=1;
            if(!list.contains(list.get(i)-1)) {
                while (list.contains(left+1)) {
                    left++;
                    count++;
                }
                maxlen=Math.max(maxlen,count);
            }
        }
        return maxlen;
    }
}
