import java.util.*;

public class Bai04 {
    public static void main(String[] args) {

        // Danh sách ca bệnh trong ngày
        List<String> danhSach = Arrays.asList("Cúm A", "Sốt xuất huyết", "Cúm A", "Covid-19", "Cúm A", "Sốt xuất huyết");

        // TreeMap để vừa đếm vừa sắp xếp
        Map<String, Integer> thongKe = new TreeMap<>();

        // Duyệt danh sách để đếm
        for (String benh : danhSach) {
            if (thongKe.containsKey(benh)) {
                thongKe.put(benh, thongKe.get(benh) + 1);
            } else {
                thongKe.put(benh, 1);
            }
        }

        // In báo cáo
        System.out.println("báo cáo thống kê:");
        for (Map.Entry<String, Integer> entry : thongKe.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " ca");
        }
    }
}