package aptech;

//nhap 10 so nguyen luu vao mang, hien 10 so, tinh tong
import java.util.Scanner;
public class Vdmang {
    public static void main(String[] args) {
        int[] songuyen = new int[10];
        Scanner scanner = new Scanner(System.in);
        for(int i = 0; i<songuyen.length; i++){
            songuyen[i] = scanner.nextInt();
        }

        System.out.println("Cac so trong mang: ");
        for (int i = 0; i<songuyen.length; i++){
            System.out.println("So thu "+i+" "+songuyen[i]);
        }

        int tong = 0;
        for (int n = 0; n<songuyen.length; n++){
            tong+=songuyen[n];
        }
        System.out.println("Tong cac so trong mang: "+tong);

        int tongchan=0;
        for (int n = 0; n<songuyen.length; n++){
            int tempchan = songuyen[n];
            if(tempchan%2==0){
                tongchan+=songuyen[n];
            }
            //tong so chan
        }
        System.out.println("Tong cac so chan: "+tongchan);

        int tongle=0;
        for (int n = 0; n<songuyen.length; n++){
            int temple = songuyen[n];
            if(temple%2!=0){
                tongle+=songuyen[n];
            }
            //tong so le
        }
        System.out.println("Tong cac so le: "+tongle);

        scanner.close();
    }
    
}
