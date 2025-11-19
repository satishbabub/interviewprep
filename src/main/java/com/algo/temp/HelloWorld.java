package main.java.com.algo.temp;

import java.util.List;

public class HelloWorld {
   // private final FunctionalInterfaceExample fie;
    public static void main(String[] args) {
        System.out.println("Hello World!");
    //    System.out.println(fie.greet());
        FunctionalInterfaceExample functionalInterfaceExample = ()-> "Hello FI";
        System.out.println(functionalInterfaceExample.greet());

        //TestLombokNonnull test = new TestLombokNonnull(null);
       // System.out.println(test.getName());

        List<String> names = List.of("abc", "xyz", "cab", "zyx");
        //List<String> newList = names.stream().filter(name -> !name.equals("cab")).collect(Collectors.toList());
        names.stream().filter(HelloWorld::notCab).forEach(System.out::println);
    }

    private static boolean notCab(String name){
        return !name.equals("cab");
    }
}
