package main.java.com.algo.general;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class TreesetImpl {
    public static void main(String[] args) {
        Set<Integer> treeSet = new TreeSet<>((o1, o2) -> o1 - o2);
        treeSet.add(8);
        treeSet.add(4);
        treeSet.add(2);
        treeSet.add(1);

        treeSet.stream().forEach(System.out::println);
        System.out.println("\n\n");
        Set<Integer> linkedSet = new LinkedHashSet();
        linkedSet.add(8);
        linkedSet.add(4);
        linkedSet.add(2);
        linkedSet.add(1);

       // linkedSet.stream().forEach(System.out::println);

        Iterator<Integer> iterator = linkedSet.iterator();

        iterator.forEachRemaining(System.out::println);

        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }

    }

    /*TreeSet orders elements but doesn't preserve insertion order*/
}
