public class BusFareCalculator {

    public double calculateBusFare(int age, double baseFare) {
        // Kiểm tra đầu vào hợp lệ
        if (age < 0 || age > 120 || baseFare < 10000 || baseFare > 1000000) {
            throw new IllegalArgumentException("Đầu vào không hợp lệ.");
        }

        // Tính giá vé theo độ tuổi
        if (age < 6) {
            return 0;
        } else if (age <= 17) {
            return baseFare * 0.5;
        } else if (age <= 59) {
            return baseFare;
        } else {
            return baseFare * 0.7;
        }
    }
}
