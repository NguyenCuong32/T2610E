package labjavaoop;

public class InheritanceDemo {
    public static void main(String[] args) {
        SalesEmployee employee = new SalesEmployee("Lan", 3);
        System.out.println(employee.getName());
        System.out.println(employee.getSales());
    }
}

class Employee {
    private final String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class SalesEmployee extends Employee {
    private final int sales;

    public SalesEmployee(String name, int sales) {
        super(name);
        this.sales = sales;
    }

    public int getSales() {
        return sales;
    }
}
