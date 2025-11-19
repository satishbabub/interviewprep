package main.java.com.algo.temp;

public class ExceptionHandlingTest {
    public static void main(String[] args)  throws Exception {
        System.out.println(String.format("getpolicysettings svc response: %S", "sometext"));
        System.out.println("Before Exception...");
        try {
            throw new Exception("Exception");
        } catch (Exception e) {
            //throw e;
        }
        System.out.println("After Exception..."); //WON'T COMPILE - UNREACHABLE IF WE RETHROW THE EXCEPTION
    }

}
