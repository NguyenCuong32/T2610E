package oop_polymorphism;

public class MainOP {
    public static void main(String[] args) {
        Animal[] animals = {new Dog(), new Cat()};
        for (Animal animal : animals) {
            // Java chọn phương thức dựa trên đối tượng thực tế.
            animal.makeSound();
        }
    }
}
