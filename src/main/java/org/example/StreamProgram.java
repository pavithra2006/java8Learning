package org.example;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collectors;

public class StreamProgram {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(32,32,5,4,3,3);
        List<Integer> duplicatesRemoed = list.stream().distinct().collect(Collectors.toList());
        duplicatesRemoed.forEach(System.out::println); // insertion order preserved
        System.out.println("************");
        // using normal set converstion
        HashSet<Integer> hashset = new HashSet<>(list);
        hashset.forEach(System.out::println); // insertion order not preserved
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>(list);
        linkedHashSet.forEach(System.out::println); // insertion order preserved
    }
}
