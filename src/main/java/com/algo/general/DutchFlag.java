package main.java.com.algo.general;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DutchFlag {
    public static void main(String[] args) {
        int[] arr = {0,1,2,0,1,2};//{2,2,0,0,1,1};
        //sortColors(arr);
        swapSolution(arr);
        for (int i:arr){
            System.out.println(i);
        }
    }

    public static void swapSolution(int[] nums){
        int l = 0;
        int m = 0;
        int h = nums.length - 1;
        while(m <= h){
            if(nums[m] == 0){
                int temp = nums[m];
                nums[m] = nums[l];
                nums[l] = temp;
                m++;
                l++;
            }
            else if(nums[m] == 2){
                int temp = nums[m];
                nums[m] = nums[h];
                nums[h] = temp;
                h--;
            }
            else if(nums[m] == 1){
                m++;
            }
        }
    }

    public static void sortColors(int[] nums) {
        if(nums.length <= 2){
            return;
        }
        if(nums.length == 3)
        {
            nums[0] = 1;
            nums[1] = 2;
            nums[2] = 3;
        }
        int val = nums.length/3;
        int number = 0;
        for(int i=0;i<nums.length;){
            int j = 0;
            while(j++ < val){
                nums[i++] = number;
            }
            number ++;
        }

    }
}
