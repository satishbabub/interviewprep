package main.java.com.algo.leetcode;

import java.util.Arrays;
import java.util.LinkedList;

// https://leetcode.com/problems/merge-intervals/
public class MergeIntervals {
    public static void main(String[] args) {
        //int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
        int[][] intervals = {{1,4}, {4,7}};
        int[][] result = merge(intervals);
        for (int[] item:result) {
            Arrays.stream(item).forEach(System.out::print);
        }
    }

    private static int[][] merge(int[][] intervals){
        LinkedList<int[]> linkedList = new LinkedList<>();
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        for (int[] item:intervals) {
            if(linkedList.isEmpty() || linkedList.getLast()[1] < item[0]){
                linkedList.add(item);
            } else {
                linkedList.getLast()[1] = Math.max(linkedList.getLast()[1], item[1]);
            }
        }

        return linkedList.toArray(new int[linkedList.size()][]);
    }
}


