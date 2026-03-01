import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Bai02 {
    public static void main(String[] args) {
        // Tạo HashMap lưu danh mục thuốc
        Map<String, String> danhMucThuoc = new HashMap<>();
        // Thêm 5 loại thuốc
        danhMucThuoc.put("T01", "Paracetamol");
        danhMucThuoc.put("T02", "Ibuprofen");
        danhMucThuoc.put("T03", "Amoxicillin");
        danhMucThuoc.put("T04", "Vitamin C");
        danhMucThuoc.put("T05", "Aspirin");
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã thuốc ");
        String maThuoc = sc.nextLine();

        // Kiểm tra mã thuốc có tồn tại không
        if (danhMucThuoc.containsKey(maThuoc)) {
            System.out.println("Tên thuốc: " + danhMucThuoc.get(maThuoc));
        } else {
            System.out.println("Thuốc không tồn tại");
        }
    }
}