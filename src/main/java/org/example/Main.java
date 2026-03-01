package org.example;


import java.util.Arrays;
import java.util.List;

interface Add {
    int additionMethod(int a, int b);
}

public class Main {
    public static void main(String[] args) {
        Add sum = (a, b) -> a + b;
        System.out.println(sum.additionMethod(5, 10));

        //lamda with collection
        List<String> names = Arrays.asList("Alice", "Bob", "Catrine", "David", "Expresso");
        names.forEach(name -> System.out.println(name));

        //lamda with streams
//        names.stream().filter(name -> name.startsWith("A") || name.startsWith("C")).map(String::toUpperCase).forEach(System.out::println);
        names.stream().filter(n -> n.startsWith("B") & n.endsWith("b")).map(n->n.toLowerCase()).forEach(System.out::println);
    }
}
