package labjavacoban;

//Nhập số kiện n từ 1 đến 100, sau đó nhập khối lượng nguyên của từng kiện, từ 1 đến 30 kg. Mỗi kiện có giá 15.000 đồng cho 2 kg đầu hoặc ít hơn. Mỗi kg tiếp theo đến hết kg thứ 5 tính 6.000 đồng. Mỗi kg từ kg thứ 6 trở đi tính 4.000 đồng. Viết hàm tính cước cho một kiện. Nếu tổng cước từ 100.000 đồng trở lên, giảm 10% trên tổng cước. In tổng trước giảm và số tiền phải trả, mỗi kết quả trên một dòng.
import java.util.Locale;
import java.util.Scanner;

/**
 * Lớp biểu diễn bài toán tính cước vận chuyển cho nhiều kiện hàng.
 */
class ShippingCalculator {
    private static final long BASE_FEE = 15_000L;
    private static final long TIER_2_RATE = 6_000L;
    private static final long TIER_3_RATE = 4_000L;
    private static final long DISCOUNT_THRESHOLD = 100_000L;

    /**
     * Tính cước cho một kiện hàng dựa trên khối lượng nguyên (kg).
     * - Tối đa 2 kg đầu (hoặc ít hơn): 15.000đ
     * - Từ kg thứ 3 đến kg thứ 5 (tối đa 3 kg): 6.000đ / kg
     * - Từ kg thứ 6 trở đi: 4.000đ / kg
     */
    public static long calculateItemFee(int weight) {
        long fee = BASE_FEE;

        if (weight > 2) {
            int tier2Weight = Math.min(weight, 5) - 2;
            fee += tier2Weight * TIER_2_RATE;
        }

        if (weight > 5) {
            int tier3Weight = weight - 5;
            fee += tier3Weight * TIER_3_RATE;
        }

        return fee;
    }

    /**
     * Tính tổng cước của danh sách khối lượng các kiện hàng.
     */
    public long calculateTotalBeforeDiscount(int[] weights) {
        long total = 0L;
        for (int weight : weights) {
            total += calculateItemFee(weight);
        }
        return total;
    }

    /**
     * Tính số tiền phải trả sau khi áp dụng giảm giá 10%
     * nếu tổng cước từ 100.000 đồng trở lên.
     */
    public double calculateFinalAmount(long totalBeforeDiscount) {
        if (totalBeforeDiscount >= DISCOUNT_THRESHOLD) {
            return totalBeforeDiscount * 0.9;
        }
        return totalBeforeDiscount;
    }
}

public class Bai20 {
    private static void printAmount(double amount) {
        if (amount == (long) amount) {
            System.out.println((long) amount);
        } else {
            System.out.printf(Locale.US, "%.1f%n", amount);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] weights = new int[n];

        // Nhập khối lượng từng kiện hàng bằng vòng lặp
        for (int i = 0; i < n; i++) {
            weights[i] = scanner.nextInt();
        }
        scanner.close();

        ShippingCalculator calculator = new ShippingCalculator();
        long totalBeforeDiscount = calculator.calculateTotalBeforeDiscount(weights);
        double finalAmount = calculator.calculateFinalAmount(totalBeforeDiscount);

        System.out.println(totalBeforeDiscount);
        printAmount(finalAmount);
    }
}