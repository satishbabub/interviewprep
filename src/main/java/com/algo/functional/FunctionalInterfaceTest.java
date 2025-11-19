package main.java.com.algo.functional;

public class FunctionalInterfaceTest {
    public static void main(String[] args) {
        Hello hello = (String name) -> "Hello " + name;
        System.out.println(hello.greet("Satish"));
       // String greetMsg = (String name) -> "Hello " + name;// This doesn't work as the target type of lambda should be an interface
       // System.out.println((String name) -> "Hello " + name);// This also doesn't work as lambda should return an interface
    }
}

@FunctionalInterface
interface Hello{
    public String greet(String name);
}
