package main.java.com.algo.assessment;

import java.util.List;

public class SecondMinElement {
    public static void main(String[] args) {
        List<Integer> input = List.of(1, 5, 3, 13, 19, 3, 17, 11, 3);
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = smallest - 1;

        //Streaming solution
        input.stream().distinct().sorted().skip(1).findFirst().ifPresent(System.out::println);

        for (int i = 0; i < input.size(); i++) {
            if(input.get(i) < smallest) {
                secondSmallest = smallest;
                smallest = input.get(i);
            } else if(input.get(i) < secondSmallest) {
                secondSmallest = input.get(i);
            }
        }
        System.out.printf("second smallest is %d and smallest is %d", secondSmallest, smallest);
    }

}
