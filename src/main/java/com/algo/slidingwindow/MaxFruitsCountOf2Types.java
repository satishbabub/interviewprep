package main.java.com.algo.slidingwindow;

import java.util.HashSet;
import java.util.Set;

public class MaxFruitsCountOf2Types {
    public static void main(String[] args) {
        System.out.println(findLength(new char[]{'A','B','C','A','C'}));
        System.out.println(findLength(new char[]{'A','B','C','B','C','B'}));
    }

    private static int findLength(char[] fruits) {
        int result = 0;
        int start = 0, end = 0;
        Set<Character> fruitSet = new HashSet<>();
        while(end < fruits.length){
            if (!fruitSet.contains(fruits[end])){
                fruitSet.add(fruits[end]);
            }
            end++;
            if(fruitSet.size() > 2){
                fruitSet.remove(fruits[start++]);
            }
            if(fruitSet.size() == 2){
                result = Math.max(result, end-start);
            }
        }
        return result;
    }
}
