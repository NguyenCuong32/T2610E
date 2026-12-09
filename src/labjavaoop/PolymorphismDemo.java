package labjavaoop;

public class PolymorphismDemo {
    public static void main(String[] args) {
        Delivery[] orders = {
            new StandardDelivery(),
            new ExpressDelivery()
        };

        int total = 0;
        for (Delivery order : orders) {
            int fee = order.fee();
            System.out.println(fee);
            total += fee;
        }
        System.out.println(total);
    }
}

class Delivery {
    public int fee() {
        return 0;
    }
}

class StandardDelivery extends Delivery {
    @Override
    public int fee() {
        return 20_000;
    }
}

class ExpressDelivery extends Delivery {
    @Override
    public int fee() {
        return 45_000;
    }
}
