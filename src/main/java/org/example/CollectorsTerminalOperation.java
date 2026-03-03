package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class CollectorsTerminalOperation {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("One", "Two","Three","Four","Five");
        list.stream().map(String::toUpperCase).forEach(System.out::println);

    }
}
