package main.java.com.algo.general;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RemoveElementsFromArrayList {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(3);
        nums.add(4);
        nums.add(5);
        nums.add(6);
        nums.add(7);
        nums.add(8);
        nums.add(9);
        nums.add(10);
        System.out.println("Before: "+nums);
        /*for (int i = 0; i < nums.size(); i++) {
            if(i%2==0){
                nums.remove(i);
            }  //Deletes incorrect values
        }*/
        Iterator<Integer> iterator = nums.iterator();
        int num = 0;
        while (iterator.hasNext()){
            num = iterator.next();
            if(num%2 == 0){
                iterator.remove();
            }
        }
      //  nums.removeIf(num -> num%2 ==0);
        System.out.println("After: "+nums);
    }
}
