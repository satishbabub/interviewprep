package main.java.com.algo.leetcode;

import java.util.*;

public class ReArrangeValues {
    public static void main(String[] args) {
        int[] input = new int[]{2, 4, 2, 8, 6, 4, 2};
        System.out.println(reArrange(input));
    }

    public static List<Integer> reArrange(int[] input) {
        Set<Integer> set = new LinkedHashSet();
        for (Integer value : input) {
          //  if (set.contains(value)) {
          //      set.remove(value);
          //  }
            set.add(value);
        }
        int size = set.size() - 1;

        Integer[] temp = new Integer[set.size()];
        for (Integer integer : set) {
            temp[size--] = integer;
        }
        return Arrays.asList(temp);

    }
}
