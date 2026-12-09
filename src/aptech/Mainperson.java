package aptech;
//oop part 2

//thuc hien code cua Person.java, với dữ liệu gắn bên code phía dưới
public class Mainperson {
public static void main(String[] args) {
        System.out.println("Thong tin lop T2610E!");

        // Tạo một đối tượng Person (object)
        Person linhnm = new Person();
        linhnm.setName("Nguyen My Linh");
        linhnm.setAge(20);
        linhnm.setHeight(1.65);
        linhnm.setWeight(50.0); 
        linhnm.eat();
        linhnm.sleep();
        linhnm.walk();
        linhnm.showInformation();

        Person thuqt = new Person();
        thuqt.setName("Quynh Thu");
        thuqt.setAge(19);
        thuqt.setHeight(1.60);
        thuqt.setWeight(45.0);
        thuqt.eat();
        thuqt.sleep();
        thuqt.walk();
        thuqt.showInformation();

        //lop con Asian
        Asian namA = new Asian();
        namA.setName("Nguyen Van Nam");
        namA.setAge(25);
        namA.setHeight(1.70);
        namA.setWeight(63.0);
        namA.sleep();
        namA.showInformation();
    }
}
