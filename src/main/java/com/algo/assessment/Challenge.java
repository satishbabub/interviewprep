package main.java.com.algo.assessment;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Challenge {
    public static void main(String[] args) {
        List<Integer> input = List.of(5, 3, 13, 19, 3, 17, 11, 3);
        Set<Integer> numbers = new HashSet<>(input);
        Integer secondSmallest = input.stream().distinct().sorted().skip(1).findFirst().get();
        System.out.println(secondSmallest);
    }
}
