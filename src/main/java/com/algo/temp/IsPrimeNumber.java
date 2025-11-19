package main.java.com.algo.temp;

public class IsPrimeNumber {
    public static void main(String[] args) {
        IsPrimeNumber instance = new IsPrimeNumber();
        System.out.println(instance.isPrime(0));
    }

    public boolean isPrime(int number){
        for(int i=2; i<number/2; i++){
            if(number%i == 0){
                return false;
            }
        }
        return true;
    }
}
