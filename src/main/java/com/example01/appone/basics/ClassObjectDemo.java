package com.example01.appone.basics;

public class ClassObjectDemo {
        public static void main(String[] args) {

        Person p1 = new Person();
        p1.name = "Sathish";
        p1.age = 26;
        p1.displayInfo();

        System.out.println("-----");

        Person p2 = new Person();
        p2.name = "Kumar";
        p2.age = 30;
        p2.displayInfo();
    }
    
}
