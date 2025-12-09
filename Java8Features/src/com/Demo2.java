package com;

@FunctionalInterface
interface Addable {
    int add(int a, int b);
}

public class Demo2 {
    public static void main(String[] args) {
        
        Addable addition = (a, b) -> a + b;
        
        int result = addition.add(10, 20);

        System.out.println("Sum: " + result);
    }
}

