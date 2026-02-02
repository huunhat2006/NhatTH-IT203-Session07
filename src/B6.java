import java.util.ArrayList;
import java.util.List;

public class B6 {
    public static void main(String[] args) {

        User u1 = new User(1, "an", "123");
        User u2 = new User(2, "binh", "456");
        User u3 = new User(3, "chi", "789");

        UserManager.addUser(u1);
        UserManager.addUser(u2);
        UserManager.addUser(u3);

        User found = UserManager.findById(2);
        if (found != null) {
            System.out.println("Tìm thấy user:");
            found.displayInfo();
        } else {
            System.out.println("Không tìm thấy user");
        }

    }
}

/* ================= USER ================= */
class User {
    // final: không cho phép thay đổi sau khi tạo
    private final int id;

    private String username;
    private String password;

    public User(int id, String username, String password) {
        this.id = id;           // gán 1 lần duy nhất
        this.username = username;
        this.password = password;
    }

    // chỉ cho đọc id, KHÔNG có setter
    public int getId() {
        return id;
    }

    public void displayInfo() {
        System.out.println("ID: " + id + ", Username: " + username);
    }
}

/* ================= USER MANAGER ================= */
class UserManager {

    // static: danh sách dùng chung cho toàn hệ thống
    private static List<User> users = new ArrayList<>();

    public static void addUser(User user) {
        users.add(user);
    }

    public static User findById(int id) {
        for (User u : users) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }
}
