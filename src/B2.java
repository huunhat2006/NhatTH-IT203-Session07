public class B2 {
    public static void main(String[] args) {
        // ===== KIỂU NGUYÊN THỦY =====
        int a = 10;
        int b = a;   // sao chép giá trị

        b = 20;      // thay đổi b

        System.out.println("KIỂU NGUYÊN THỦY:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("--------------------");

        // ===== KIỂU THAM CHIẾU =====
        Studentb2 sv1 = new Studentb2("B01", "An");
        Studentb2 sv2 = sv1;   // sao chép tham chiếu (địa chỉ)

        sv2.setHoTen("Bình"); // thay đổi qua sv2

        System.out.println("KIỂU THAM CHIẾU:");
        System.out.println("sv1:");
        sv1.thongTinSV();

        System.out.println("sv2:");
        sv2.thongTinSV();
    }
}

class Studentb2 {
    private String maSV;
    private String hoTen;

    public Studentb2(String maSV, String hoTen) {
        this.maSV = maSV;
        this.hoTen = hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void thongTinSV() {
        System.out.println("Mã SV: " + maSV + ", Họ tên: " + hoTen);
    }
}