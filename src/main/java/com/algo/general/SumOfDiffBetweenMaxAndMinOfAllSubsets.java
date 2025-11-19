package main.java.com.algo.general;

import java.util.Arrays;

public class SumOfDiffBetweenMaxAndMinOfAllSubsets {
    public static void main(String[] args) {
        int[] input = new int[]{4,7,9};
        Arrays.sort(input);
        int result = 0;
        int size = input.length;
        int j = 1;
        for (int i = 0; i < input.length; i++) {
            result += input[i] * (Math.pow(2, j-1) - Math.pow(2, size-j));
            j++;
        }
        System.out.println(result);
        for (int i = 0; i < input.length; i++) {

        }

    }
}
