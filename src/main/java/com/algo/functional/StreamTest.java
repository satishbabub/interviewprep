package main.java.com.algo.functional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.lang.System.*;

public class StreamTest {
    public static void main(String[] args) {
        String str = "satish";
        Map<Character, Long> charCount = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), TreeMap::new, Collectors.counting()));
        out.println(charCount);


        String newStr = "satish again and again";
        Map<String, Integer> wordCount = Arrays.stream(newStr.split(" ")).toList()
                .parallelStream()
                .flatMap(a -> Arrays.asList(a.split(" ")).stream())
                .collect(
                        Collectors.toConcurrentMap(c ->c.toLowerCase(), c -> 1,
                                Integer::sum));
        out.println(wordCount);

        String anotherStr = "satish again and again satish";
        List<String> aList = Arrays.stream(anotherStr.split(" ")).toList();
        Map<String, Long> count = aList.stream().collect(Collectors.groupingBy(Function.identity(), HashMap::new, Collectors.counting()));
        out.println(count);
        out.println("another way "+ Arrays.stream(anotherStr.split(" ")).toList().stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())));

        Character c = charCount.entrySet().stream().filter(entry -> entry.getValue() == 1).map(entry -> entry.getKey()).findFirst().get();
        out.println(c);

        List<String> names = List.of("satish", "sridhar", "ashok", "ravi", "gavin", "george", "grant");
        Map<Character, List<String>> namesMap = names.stream().collect(Collectors.groupingBy(name -> name.charAt(0)));
        out.println("grouping by first letter "+namesMap);

        List<String> names1 = List.of("satish", "satish", "ashok", "ravi", "gavin", "george", "grant");
        Map<String, List<String>> namesMap1 = names1.stream().collect(Collectors.groupingBy(name -> name));
        out.println(namesMap1);

        List<String> namesWithLength6 = names1.stream().filter(name -> name.length() >=6).toList();
        out.println(namesWithLength6);

        /*String firstInSortedList = names1.stream().sorted(Comparator.comparing(String::toString).reversed()).findFirst().get();*/
        String firstInSortedList = names1.stream().sorted(Comparator.reverseOrder()).skip(2).findFirst().get();
        out.println(firstInSortedList);

        List<String> sortedNames = names1.stream().sorted(String::compareTo).toList();
        out.println(sortedNames);

        //Names that starts with letter g
        List<String> result = names1.stream().filter(name -> name.startsWith("g")).toList();
        out.println(result);

        // max length
        out.println(names1.stream().mapToInt(name -> name.length()).max().getAsInt());

        out.println(names1.stream().distinct().sorted().toList());

        List<Integer> nums = List.of(1,2,3,4,5,6,7,8,9);
        nums.stream().sorted(Comparator.reverseOrder());

        List<Integer> topk = nums.stream().sorted(Collections.reverseOrder()).skip(6).toList();
        out.println("top K elements.. "+topk);


        List<String> vals = List.of("Ram", "Venkat", "John", "Smith", "Amanda", "Ed", "April");
        /*List<String> sortedVals = vals.stream().sorted(Comparator.comparing(String::length)).
                collect(Collectors.groupingBy(s -> s.length(), Collectors.toList())).entrySet().
                stream().map(val -> val.getValue().stream().sorted()).flatMap(e -> e).collect(Collectors.toList());*/
       /* List<String> sortedVals =  vals.stream()
                .sorted(Comparator.comparingInt(String::length)
                        .thenComparing(Comparator.naturalOrder()))
                .collect(Collectors.toList());*/

        //List<String> sortedVals = vals.stream().sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder())).collect(Collectors.toList());

        List<String>  sortedVals = vals.stream().sorted((a,b) -> {
            if(a.length() == b.length()){
                return a.compareTo(b);
            }
            return a.length()-b.length();
        }).collect(Collectors.toList());
        out.println(sortedVals);
    }

  /*  List<Integer> nums = List.of(1,2,3,4,5,6,7,8,9);
    List<Integer> evenNums = nums.stream().filter(n -> n%2==0).toList();*/


 /*   public Map<String, Integer> alterString(String input){
        return input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), TreeMap::new, Collectors.counting()))
                .entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> {
                            String count = String.valueOf(e.getValue());
                            if (count.length() > 10) {
                                return count.substring(0, 10); // Trim trailing characters if length > 10
                            } else if (count.length() < 10) {
                                return count + "0".repeat(10 - count.length()); // Append zeroes if length < 10
                            } else {
                                return count; // Length is exactly 10, do nothing
                            }
                        }
                ));
    }*/
}
