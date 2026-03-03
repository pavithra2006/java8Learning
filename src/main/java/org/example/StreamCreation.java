package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Stream;

public class StreamCreation {
    public static void main(String[] args) {
        //Stream from list
        List<String> test = Arrays.asList("abc","def","ghi");
        //Stream is an interface
        Stream<String> stream = test.stream(); // sequential stream
        Stream<String> streamparallel = test.parallelStream();// parallel stream
        stream.forEach(System.out::println); // data printed in same order
        streamparallel.forEach(System.out::println); // data printed randomly? def,ghi,abc

        //Stream from set
        HashSet<Integer> set = new HashSet<>();
        set.add(2);set.add(3);set.add(5);
        Stream<Integer> streamSet = set.stream();
        streamSet.forEach(System.out::println);

        //Stream from array
        String[] arry = {"d","dd","dddd"};
        Stream<String> streamArry = Arrays.stream(arry);
        streamArry.forEach(System.out::println);

        //Stream of Array
        Stream<String> streamArry2 = Stream.of(arry);
        streamArry2.forEach(System.out::println);
        //Stream of String
        Stream<String> streamOfString = Stream.of("abc","dss","ssd");
        streamOfString.forEach(System.out::println);
        //Stream of int
        Stream<Integer> streamOfInt = Stream.of(3,323,32);
        streamOfInt.forEach(System.out::println);

        //Stream from file
        //path is an interface
        Path path = Paths.get("C:\\Users\\User\\Downloads\\test.txt");
        try(Stream<String> streamFile = Files.lines(path)){ // always close stream as it uses io resources
            streamFile.forEach(System.out::println);
            streamFile.forEach(System.out::println);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
