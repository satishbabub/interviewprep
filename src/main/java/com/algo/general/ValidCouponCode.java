package main.java.com.algo.general;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class ValidCouponCode {
    public static void main(String[] args) {
        String[] input = new String[]{"ababab", "aabbccdd", "cabbac", "cabbacdd", "sscabbacdd", "cabbacddcabbacdd", "cabbacddcabbacddcabbacddcabbacdd", "abcdef", "ddddcabbac", "cabbacdddd", "bbccdd", "racecar" };
        System.out.println("ababab" +" -> "+ isValidCoupon("ababab"));
        System.out.println("sscabbacdd" +" -> "+ isValidCoupon("sscabbacdd"));
        /*for (String str : input) {
            System.out.println(str +" -> "+ isValidCoupon(str));
        }*/
        for (String str : input) {
            System.out.println(str +" -> "+ isValid(str)  +"  "+ isValidUsingStack(str));
        }
    }


/*    using stack not a valid solution*/

    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        char [] arr = s.toCharArray();
        for (char c : arr) {
            if(stack.isEmpty() || c!=stack.peekLast()) {
                stack.push(c);
            }else if(c==stack.peekFirst()) {
                stack.pop();
            }
        }
        return stack.isEmpty();
    }

    public static boolean isValidUsingStack(String s){
        Stack<Character> stack = new Stack<>();
        char[] chars = s.toCharArray();
        for (char c:chars) {
            if(stack.isEmpty() || stack.peek() != c){
                stack.push(c);
            } else if(c == stack.peek()){
                stack.pop();
            }
        }

        return stack.isEmpty();
    }

    private static boolean isValidCoupon(String str) {
        if (str.length() == 0)
            return true;
        /*if (str.length() % 2 != 0)
            return false;*/
        int leftIndex = 0;
        int rightIndex = str.length() - 1;
        while (leftIndex < rightIndex && str.charAt(leftIndex) == str.charAt(leftIndex + 1))
            leftIndex += 2;
        while (leftIndex < rightIndex && str.charAt(rightIndex) == str.charAt(rightIndex - 1))
            rightIndex -= 2;
        if (leftIndex > rightIndex)
            return true;
        int newStringLength = (rightIndex - leftIndex +1);
        String newStr = str.substring(leftIndex, rightIndex+1);
        int expandRtIndx = newStringLength/2;
        int expandLtIndx = expandRtIndx - 1;
        while (expandLtIndx >= 0 && expandRtIndx < newStringLength && newStr.charAt(expandLtIndx) == newStr.charAt(expandRtIndx)) {
            expandLtIndx -= 1;
            expandRtIndx += 1;
        }
       // if (expandLtIndx == leftIndex && expandRtIndx == rightIndex)
        if(expandLtIndx < 0)
            return true;

        return false;
    }
}
