package aptech;

//chu thich
/* chu thich
nhieu dong
 */
public class Main {
    public static void main(String[] args) {

        // System.out.println("cong hai so \n" );
        // int result1=add (5,10); //gọi hàm
        // System.out.println("Result = " +result1);

        // showInformation("Nguyen van Nam", 23, "Male");

        numChanLe(37);
        numChanLe(38);

    }

    // định nghĩa hàm
    // ten ham la add
    // tham so a, b
    public static int add(int a, int b) {
        return a + b;
    }

    public static float div(int m, int n) {
        return (m + n)/2;
    }

    //
    public static void numChanLe(int number) {
        // so % 2 != 0
        // so chia het cho 2 va du 0
        if (number % 2 != 0) {
            System.out.println("So " + number + " la so le");
        } else
            System.out.println("So " + number + " la so chan");
    }
    //

    // ham hien chu
    public static void showInformation(String name, int age, String gender) {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);

    }

}
