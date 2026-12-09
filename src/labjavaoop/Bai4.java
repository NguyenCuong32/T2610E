package labjavaoop;

/*
Dễ · Kế thừa
Viết Computer có assetCode private và getAssetCode(). Tạo Laptop extends Computer với batteryPercent private và Desktop extends Computer với monitorCount private. Constructor lớp con nhận mã tài sản cùng dữ liệu riêng, gọi super(assetCode). Cung cấp phương thức đọc các thuộc tính riêng.
Ca kiểm thử  Laptop có mã LT01 và pin 80%. Desktop có mã DT02 và 2 màn hình. In mã bằng getAssetCode() trên cả hai đối tượng.
Gợi ý  Đặt mã tài sản ở Computer. Dùng getAssetCode() ở nơi cần truy cập mã.

*/
class Computer{
    private String assetCode;

    public Computer(String assetCode) {
        this.assetCode = assetCode;
    }

    public String getAssetCode() {
        return assetCode;
    }
}

//ke thua tu Computer
class Laptop extends Computer {
    private int batteryPercent;

    public Laptop(String assetCode, int batteryPercent) {
        super(assetCode);
        this.batteryPercent = batteryPercent;
    }

    public int getBatteryPercent() {
        return batteryPercent;
    }
}

class Desktop extends Computer {
    private int monitorCount;

    public Desktop(String assetCode, int monitorCount) {
        super(assetCode);
        this.monitorCount = monitorCount;
    }

    public int getMonitorCount() {
        return monitorCount;
    }
}


public class Bai4 {
    public static void main(String[] args) {
        Laptop laptop = new Laptop("LT01", 80);
        Desktop desktop = new Desktop("DT02", 2);

        System.out.println("Ma Laptop: " + laptop.getAssetCode() + ", Pin: " + laptop.getBatteryPercent() + "%");
        System.out.println("Ma Desktop: " + desktop.getAssetCode() + ", So man hinh: " + desktop.getMonitorCount());
    }

}

//so sanh String
/*
if ("LT01".equals(laptop.getAssetCode())) {
    System.out.println("Dung ma LT01");
}
*/