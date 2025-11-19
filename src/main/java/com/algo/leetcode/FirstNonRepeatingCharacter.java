package main.java.com.algo.leetcode;

import java.util.LinkedHashSet;
import java.util.Set;

/*We need either two different data structures or two iterations
 - with single hashset that maintains insertion order doesn't work*/
public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        System.out.println(firstNonRepeatingChar("geeksforgeeks"));
        System.out.println(firstNonRepeatingChar("aaaaaaaaa"));
    }

    public static Character firstNonRepeatingChar(String str){
        Set<Character> charSet = new LinkedHashSet();
        for(Character c:str.toCharArray()){
            if(charSet.contains(c)){
                charSet.remove(c);
            } else{
                charSet.add(c);
            }
        }
       /* if(charSet.stream().findFirst() != null){
            return charSet.stream().findFirst().get();
        }*/
         return charSet.iterator().next();
    }
}
