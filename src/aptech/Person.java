package aptech;
//oop part 1
//"implements IPerson"
public class Person implements IPerson{

    //thuoc tinh
    public String name;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int age;
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public double height;
    public double getHeight() {
        return height;
    }
    public void setHeight(double height) {
        this.height = height;
    }

    public double weight;
    public double getWeight() {
        return weight;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }

    //hanh vi
    public void eat() {
        System.out.println(name + " is eating.");
    }
    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
    public void walk() {
        System.out.println(name + " is walking.");
    }


    public void showInformation(){
        System.out.println(name + ". Tuoi: " +age);

    }

}
