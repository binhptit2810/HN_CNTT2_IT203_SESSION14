import java.util.LinkedHashSet;
import java.util.Set;

public class Bai01 {
    public static void main(String[] args) {
        // Tạo LinkedHashSet để:
        // 1. Không trùng lặp
        // 2. Giữ nguyên thứ tự thêm vào
        Set<String> danhSachBenhNhan = new LinkedHashSet<>();
        // Input
        danhSachBenhNhan.add("Nguyễn Văn A – Yên Bái");
        danhSachBenhNhan.add("Trần Thị B – Thái Bình");
        danhSachBenhNhan.add("Nguyễn Văn A – Yên Bái"); // Trùng -> tự loại bỏ
        danhSachBenhNhan.add("Lê Văn C – Hưng Yên");
        // Output
        System.out.println("Danh sách gọi khám:");
        for (String ten : danhSachBenhNhan) {
            System.out.println(ten);
        }
    }
}