package main.java.com.algo.temp;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class HashSetTest {
    Map<Integer, Set<String>> successfulPolicies = new HashMap<>();
    Map<Integer, Set<String>> failures = new HashMap<>();

    public static void main(String[] args) {
        HashSetTest setTest = new HashSetTest();
        setTest.successfulPolicies.put(1, Set.of("One"));
        setTest.failures.put(2, Set.of("Two"));
        System.out.println(setTest.getTotalCount());
    }

    public int getTotalCount() {
        Set<Integer> temp = new HashSet<>(successfulPolicies.keySet());
        temp.addAll(failures.keySet());
        return temp.size();
    }
}
