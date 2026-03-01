package org.example;

import java.util.ArrayList;

@java.lang.FunctionalInterface
interface ZeroParam{
    void display();
}
public class ZeroParamLamda {
    public static void main(String[] args) {
        ZeroParam interfaceObj = ()-> System.out.println("Zero param lamda expression");
        interfaceObj.display();

        //1param lamda
        ArrayList<Integer> sample = new ArrayList<>();
        sample.add(2); sample.add(10); sample.add(3); sample.add(7);
        sample.forEach(n-> System.out.println(n));

//        Note: The forEach() method internally uses the Consumer<T> functional interface, which takes one argument and performs an action.
        sample.forEach(n->{
            if(n%2==0){
                System.out.println(n);
            }});}}
