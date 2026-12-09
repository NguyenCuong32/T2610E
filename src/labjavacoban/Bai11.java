package labjavacoban;
/*
Nhập số phút gửi xe m, từ 1 đến 1.440 (=24h). 
Mỗi giờ bắt đầu được tính là một giờ. 
Hai giờ đầu có giá 5.000 đồng mỗi giờ, 
các giờ sau có giá 3.000 đồng mỗi giờ. 
Tổng tiền tối đa 30.000 đồng cho một lượt. 
In số tiền bằng đồng, dưới dạng một số nguyên.
*/
import java.util.Scanner; 

public class Bai11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int minute = scanner.nextInt();
        
        int hours = calTime(minute); //gọi calTime đổi input minute sang hours
        int money = payment(hours); //gọi payment tính tiền theo hours
        System.out.println(money);

        scanner.close();

    }

    public static int calTime(int minute){
        //mỗi giờ bắt đầu được tính là 1 giờ -> làm tròn lên=Math.ceil
        int hours = (int) Math.ceil(minute / 60.0);

        return hours;
    }

    public static int payment(int hours){
        int money;
        //2 tiếng đầu hoặc ít hơn
        if (hours <= 2) {
            money = hours * 5000;
        } 
        else //sau 2 tiếng
        {
            money = 2 * 5000 + (hours - 2) * 3000;
        }
        //tối đa
        if (money > 30000) {
            money = 30000;
        }



        return money;
    }

    
}
