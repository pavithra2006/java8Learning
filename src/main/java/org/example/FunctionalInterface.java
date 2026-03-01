package org.example;

@java.lang.FunctionalInterface
interface Sample {
    int multiply(int a);
    default void normal() {
        System.out.println("Helllo");
    }
}
public class FunctionalInterface {
    public static void main(String[] args) {
        Sample functionalInterfaceObj = (a) -> a * 2;
        System.out.println(functionalInterfaceObj.multiply(5));
        functionalInterfaceObj.normal();
    }
}
