package oop_inheritance;

public class MainOI {
    public static void main(String[] args) {
        Student student = new Student("Linh", "T2610E");
        student.introduce(); // Phương thức được kế thừa từ Person.
        student.study();     // Phương thức riêng của Student.
    }
}
