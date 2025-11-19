package main.java.com.algo.slidingwindow;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringKDistinctChars {
    public static void main(String[] args) {
        System.out.println(findLength("araaci", 2));
        System.out.println(findLength("araaci", 1));
        System.out.println(findLength("cbbebi", 3));
        System.out.println(findLength("aaaaaaa", 2));
    }

    private static int findLength(String input, int size) {
        int result = 0;
        Set<Character> charSet = new HashSet<>();
        int start = 0, end = 0;
        while (end < input.length()) {
            if (!charSet.contains(input.charAt(end))) {
                charSet.add(input.charAt(end));
            }
            end++;
            if (charSet.size() > size) {
                charSet.remove(input.charAt(start++));
            }
            if (charSet.size() == size) {
                result = Math.max(result, (end - start));
            }
        }
        return result;
    }
}
