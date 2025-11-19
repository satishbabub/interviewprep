package main.java.com.algo.temp;

public class StringFormat {
    public static void main(String[] args) {
        String str = "this is %s and this %s";
        String newString = String.format(str, "First", "S");
        System.out.println(newString);
        System.out.println(String.format(str, "First", "Second"));
        //System.out.println(String.format(str, "First"));// Will throw exception - MissingFormatArgumentException
    }
}
