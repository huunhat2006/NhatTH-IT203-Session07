public class B5 {
    public static void main(String[] args) {

        double diem = 8.5;

        // Sử dụng hằng số static final
        if (diem >= Config.MIN_SCORE && diem <= Config.MAX_SCORE) {
            System.out.println("Điểm hợp lệ: " + diem);
        } else {
            System.out.println("Điểm KHÔNG hợp lệ");
        }

    }
}

class Config {

    // Các hằng số - static final
    public static final double MAX_SCORE = 10.0;
    public static final double MIN_SCORE = 0.0;
}
