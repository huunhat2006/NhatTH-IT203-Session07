public class B4 {
    public static void main(String[] args) {

        ClassRoom sv1 = new ClassRoom("Nguyễn Văn An");
        ClassRoom sv2 = new ClassRoom("Trần Thị Bình");
        ClassRoom sv3 = new ClassRoom("Lê Văn C");

        sv1.dongQuy(100_000);
        sv2.dongQuy(200_000);
        sv3.dongQuy(150_000);

        ClassRoom.xemQuyLop();
    }
}

class ClassRoom {

    // Biến static - quỹ chung của lớp
    private static long classFund = 0;

    // Biến instance - riêng từng sinh viên
    private String tenSinhVien;

    public ClassRoom(String tenSinhVien) {
        this.tenSinhVien = tenSinhVien;
    }

    // Phương thức instance: sinh viên đóng tiền
    public void dongQuy(long soTien) {
        classFund += soTien;
        System.out.println(tenSinhVien + " đã đóng: " + soTien + " VNĐ");
    }

    // Phương thức static: xem tổng quỹ lớp
    public static void xemQuyLop() {
        System.out.println("Tổng quỹ lớp hiện tại: " + classFund + " VNĐ");
    }
}
