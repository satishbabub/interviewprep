package main.java.com.algo.general;

public class CharTest {
    public static void main(String[] args) {
        String str = "abcdefghijklmnopqrstuvwxyz";
        int[] numbers = new int[26];
        for (int i = 0; i < 26; i++) {
            numbers[str.charAt(i) - 97] = i;
        }
        for (int i:numbers) {
            System.out.println(i);
        }
        System.out.println('A' +1);
    }
}
