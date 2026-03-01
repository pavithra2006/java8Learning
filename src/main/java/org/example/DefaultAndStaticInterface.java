package org.example;

interface Car {
    default void turnOnAlarm() {System.out.println("Alarm on");}
    default void turnOffAlarm() {System.out.println("Alarm off");}
    String brandName();
    static void staticInterface(){
        System.out.println("Test static interface");
    }
}
public class DefaultAndStaticInterface implements Car {
    String brandName;
    public DefaultAndStaticInterface(String input) {// constructor
        brandName = input;
    }
    public String brandName() {// implementaion of abstract method
        return brandName;
    }
    public static void main(String[] args) {
        DefaultAndStaticInterface obj =new DefaultAndStaticInterface("BMW");
        System.out.println(obj.brandName());
        obj.turnOffAlarm();
        obj.turnOnAlarm();
        Car.staticInterface();
    }}


