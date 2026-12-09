package oop_inheritance;

public class Person {
    private final String name;

    public Person(String name) {
        this.name = name;
    }

    public void introduce() {
        System.out.println("Xin chào, tôi là " + name + ".");
    }
}
