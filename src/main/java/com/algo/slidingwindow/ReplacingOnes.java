package main.java.com.algo.slidingwindow;

import java.util.HashMap;
import java.util.Map;

public class ReplacingOnes {
    public static void main(String[] args) {
        System.out.println(findLength(new int[]{0,1,1,0,0,0,1,1,0,1,1}, 2));
        System.out.println(findLength(new int[]{0,1,0,0,1,1,0,1,1,0,0,1,1}, 3));
    }

    private static int findLength(int[] input, int size) {
        int result = 0;
        int start = 0, end = 0;
        Map<Integer, Integer> digitCount = new HashMap<>();
        int maxRepeatingDigitCount = 0;
        while (end<input.length){
            digitCount.put(input[end], digitCount.getOrDefault(input[end], 0)+1);
            maxRepeatingDigitCount = Math.max(maxRepeatingDigitCount, digitCount.get(input[end]));
            end++;
            if(end-start-maxRepeatingDigitCount > size){
                digitCount.put(input[start], digitCount.get(input[start++]) - 1);
            }
            result = Math.max(result, end-start);
        }

        return result;
    }
}
