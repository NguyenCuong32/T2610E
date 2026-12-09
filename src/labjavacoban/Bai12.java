package labjavacoban;

//import java.util.Locale;
/*
Nhập hai số nguyên dương a và b, mỗi số tối đa 100.000. 
Viết hai hàm để tính ước chung lớn nhất và bội chung nhỏ nhất. 
In hai kết quả theo thứ tự đó, mỗi kết quả trên một dòng. 
Bội chung nhỏ nhất có thể vượt phạm vi int.
*/
import java.util.Scanner;

//uoc chung lon nhat (ucln) la so lon nhat ma a va b deu chia het cho ucln
//boi chung nho nhat (bcnn) la so nho nhat ma bcnn chia het cho a va b
public class Bai12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        // goi ham uoc chung lon nhat
        System.out.println(ucln(a, b));
        // goi ham boi chung nho nhat
        System.out.println(bcnn(a, b));

        scanner.close();
    }

    // ham uoc chung lon nhat
    public static int ucln(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        if (b == 0) {
            return a;
        }
        if (a == 0) {
            return b;
        } else {
            if (b == a) {
                return a;
            } else {
                while (b != 0) {
                    int du = a % b;
                    a = b;
                    b = du;
                }
                return a;
            }
        }

    }

    // ham boi chung nho nhat
    public static int bcnn(int a, int b){
        return (a * b) / ucln(a, b);
    }
}
