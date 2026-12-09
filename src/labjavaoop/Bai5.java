package labjavaoop;
/*
Vừa · Kế thừa và ghi đè
Viết Employee có tên và mức lương cơ bản (đồng) được truyền vào constructor. Phương thức monthlyPay() trả về lương cơ bản. Lớp SalesEmployee ghi đè monthlyPay() để cộng hoa hồng bằng 50.000 đồng nhân số đơn hàng. Dùng long cho giá trị tiền và giả sử đầu vào hợp lệ.
Ca kiểm thử  Employee với lương cơ bản 6.000.000 nhận 6.000.000. SalesEmployee cùng mức lương và 8 đơn nhận 6.400.000. Với 0 đơn, kết quả là 6.000.000.
Gợi ý  Dùng super.monthlyPay() để lấy lương cơ bản, sau đó cộng 50_000L * orderCount.

*/

class Employee{
    private String name;
    private long baseSalary;

    public Employee(String name, long baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public long getBaseSalary() {
        return baseSalary;
    }

    public long monthlyPay() {
        return baseSalary;
    }
}

class SalesEmployee extends Employee {
    private int orderCount;
    private static final long COMMISSION_PER_ORDER = 50_000L;

    public SalesEmployee(String name, long baseSalary, int orderCount) {
        super(name, baseSalary);
        this.orderCount = orderCount;
    }

    public int getOrderCount() {
        return orderCount;
    }

    @Override
    public long monthlyPay() {
        return super.monthlyPay() + COMMISSION_PER_ORDER * orderCount;
    }
}

public class Bai5{
    public static void main(String[] args) {
        Employee emp = new Employee("An", 6_000_000L);
        SalesEmployee sales8 = new SalesEmployee("Binh", 6_000_000L, 8);
        SalesEmployee sales0 = new SalesEmployee("Chi", 6_000_000L, 0);

        System.out.println("Employee monthlyPay: " + emp.monthlyPay());
        System.out.println("SalesEmployee (8 don) monthlyPay: " + sales8.monthlyPay());
        System.out.println("SalesEmployee (0 don) monthlyPay: " + sales0.monthlyPay());
    }

}
