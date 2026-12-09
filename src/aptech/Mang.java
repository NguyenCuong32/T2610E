package aptech;
//vi du mang array
public class Mang {
    public static void main(String[] args) {
        int[] sothuc = new int[10];
        sothuc[0]= 10;
        sothuc[1]= 20;
        sothuc[2]= 30;
        sothuc[3]= 40;
        sothuc[4]= 50;
        sothuc[5]= 60;
        sothuc[6]= 70;
        sothuc[7]= 80;
        sothuc[8]= 90;
        sothuc[9]= 100;
        for(int i = 0; i<sothuc.length; i++){
            System.out.println("Gia tri cua phan tu thu "+ i + " la: " + sothuc[i]);
        }
    }
}
