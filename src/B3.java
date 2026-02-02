public class B3 {
    public static void main(String[] args) {

        double diem1 = 7.5;
        double diem2 = 8.0;
        double diem3 = 4.5;

        double diemTB = ScoreUtils.tinhDiemTrungBinh(diem1, diem2, diem3);

        System.out.println("Điểm trung bình: " + diemTB);

        if (ScoreUtils.isPass(diemTB)) {
            System.out.println("Kết quả: ĐẠT");
        } else {
            System.out.println("Kết quả: KHÔNG ĐẠT");
        }
    }
}


class ScoreUtils {

    // Kiểm tra điểm đạt / không đạt
    public static boolean isPass(double diem) {
        return diem >= 5.0;
    }

    // Tính điểm trung bình
    public static double tinhDiemTrungBinh(double d1, double d2, double d3) {
        return (d1 + d2 + d3) / 3;
    }
}

