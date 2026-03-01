package org.example;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamAPI {
    public static void main(String[] args) {
        List<String> l1 = Arrays.asList("Reflection", "Collection", "Stream");
        List<String> l2 = Arrays.asList("Structure", "State", "Flow");
        List<String> l3 = Arrays.asList("Sorting", "Mapping", "Reduction", "Stream");
        // List of lists of names
        List<List<String>> listOfLists = Arrays.asList(l1, l2, l3);

        // Create a set to hold intermediate results
        Set<String> intermediateResults1 = new HashSet<>();
        Set<String> intermediateResults = new HashSet<>();

        List<String> result = listOfLists.stream()
                .flatMap(List::stream)//Flattens the nested lists into a single stream of strings
                .peek(s -> intermediateResults1.add(s))
                .filter(s -> s.startsWith("S"))
                .map(String::toUpperCase) //Converts each string in the stream to uppercase
                .distinct()
                .sorted() // sorts alphabetically
                .peek(s -> intermediateResults.add(s)) //Adds each processed element to the intermediateResults set for intermediate inspection.
                .collect(Collectors.toList()); //collects the final processed strings into a list called result.

        // Print the intermediate results
        System.out.println("Intermediate Results:");
        intermediateResults.forEach(System.out::println);
        System.out.println("Intermediate Results1: _ flatMap");
        intermediateResults1.forEach(System.out::println);

        // Print the final result
        System.out.println("Final Result:");
        result.forEach(System.out::println);
    }
}