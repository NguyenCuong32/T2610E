package oop_inheritance;

public class Student extends Person {
    private final String className;

    public Student(String name, String className) {
        super(name);
        this.className = className;
    }

    public void study() {
        System.out.println("Tôi đang học ở lớp " + className + ".");
    }
}
