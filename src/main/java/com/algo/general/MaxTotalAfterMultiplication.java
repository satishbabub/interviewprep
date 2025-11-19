package main.java.com.algo.general;

public class MaxTotalAfterMultiplication {
    public static void main(String[] args) {
        for (int i=1;i<20;i++) {
            System.out.println(String.format("%s Result is : %s,  %s", i, iterativeSol(i), recursiveSol(i)));
        }
    }

    private static long iterativeSol(int number){
        long result = 1;
        if (number <= 1) {
            result = number;
        }
        while (number > 4) {
            result *= 3;
            number -= 3;
        }
        result *= number;
        return result;
    }

    private static long recursiveSol(int number){
        if(number > 6)
            return recursiveSol(number-6) * calculateSum(6);
       else return 1;
    }

    private static int calculateSum(int number){
        if(number <=1)
            return 1;
        int temp = number/2;
        if(number%2 == 0)
            return temp * temp;
        else
            return temp * (temp+1);
    }
}
