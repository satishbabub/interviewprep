package main.java.com.algo.slidingwindow;

import java.util.HashMap;
import java.util.Map;

public class CharacterReplacement {
    public static void main(String[] args) {
        System.out.println(findLength("aabccbb", 2));
        System.out.println(findLength("abbcb", 1));
        System.out.println(findLength("abccde", 1));
    }

    private static int findLength(String input, int size) {
        int result = 0;
        int start = 0, end = 0;
        Map<Character, Integer> charMap = new HashMap<>();
        int maxRepeatCharCount = 0;
        while (end < input.length()) {
            Character currentChar = input.charAt(end);
            charMap.put(currentChar, charMap.getOrDefault(currentChar, 0) + 1);
            maxRepeatCharCount = Math.max(maxRepeatCharCount, charMap.get(currentChar));
            end++;
            if (end - start - maxRepeatCharCount > size) {
                charMap.put(input.charAt(start), charMap.get(input.charAt(start++) - 1));
            }
            result = Math.max(result, end - start);
        }
        return result;
    }
}
