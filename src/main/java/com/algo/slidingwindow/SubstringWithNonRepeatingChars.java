package main.java.com.algo.slidingwindow;

import java.util.HashSet;
import java.util.Set;

public class SubstringWithNonRepeatingChars {
    public static void main(String[] args) {
        System.out.println(findLength("aabccbb"));
        System.out.println(findLength("abbbb"));
        System.out.println(findLength("abccde"));
    }

    private static int findLength(String input) {
        int result = 0;
        int start =0, end=0;
        Set<Character> charSet = new HashSet<>();
        while(end < input.length()){
            if(!charSet.contains(input.charAt(end))){
                charSet.add(input.charAt(end++));
                result = Math.max(result, charSet.size());
            } else{
                charSet.remove(input.charAt(start++));
            }
        }
        return result;
    }
}
