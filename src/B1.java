public class B1 {
    public static void main(String[] args) {
        Student sv1 = new Student("B21DCCN001", "Nguyễn Văn An");
        Student sv2 = new Student("B21DCCN002", "Trần Thị Bình");
        Student sv3 = new Student("B21DCCN003", "Nguyễn Thị C");

        sv1.thongTinSV();
        sv2.thongTinSV();
        sv3.thongTinSV();

        Student.tongSV();
    }
}

class Student {
    private String maSV;
    private String hoTen;
    private static int totalStudent = 0;

    public Student(String maSV, String hoTen) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        totalStudent++;
    }

    public void thongTinSV() {
        System.out.println("Mã SV: " + maSV);
        System.out.println("Họ tên: " + hoTen);
        System.out.println("----------------------");
    }

    public static void tongSV() {
        System.out.println("Tổng số sinh viên: " + totalStudent);
    }
}