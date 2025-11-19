package main.java.com.algo.leetcode;

public class ProductOfElementsExcludingItself {
    public static void main(String[] args) {
        int[] input = new int[]{1, 2, 3, 4};//new int[]{6, 2, 5, 3};
        int[] result = calculate(input);
        for (int i:result) {
            System.out.println(i);
        }
    }

    private static int[] calculate(int[] input) {
        int[] result = new int[input.length];
        result[0] = 1;
        for (int i = 1; i < input.length; i++) {
            result[i] = result[i - 1] * input[i - 1];
        }
        int rightProd = 1;
        for (int i = input.length-1; i >= 0 ; i--) {
            result[i] = result[i] * rightProd;
            rightProd = rightProd * input[i];
        }
        return result;
    }
}
