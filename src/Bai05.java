import java.util.Comparator;
import java.util.TreeSet;

public class Bai05 {

    static class Patient {
        String name;
        int severity;
        int arrivalTime;
        public Patient(String name, int severity, int arrivalTime) {
            this.name = name;
            this.severity = severity;
            this.arrivalTime = arrivalTime;
        }
        @Override
        public String toString() {
            return name + " (Mức " + severity + ",đến lúc " + arrivalTime + ")";
        }
    }
    public static void main(String[] args) {
        Comparator<Patient> comparator = new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {

                if (p1.severity != p2.severity) {
                    return p1.severity - p2.severity;
                }

                if (p1.arrivalTime != p2.arrivalTime) {
                    return p1.arrivalTime - p2.arrivalTime;
                }
                return p1.name.compareTo(p2.name);
            }
        };

        TreeSet<Patient> hangDoi = new TreeSet<>(comparator);

        // Them benh nhan
        hangDoi.add(new Patient("Bệnh nhân A", 3, 800));
        hangDoi.add(new Patient("Bệnh nhân B", 1, 815));
        hangDoi.add(new Patient("Bệnh nhân C", 1, 805));

        // In thu tu xu ly
        System.out.println("thứ tự xử lí cấp cứu:");
        for (Patient p : hangDoi) {
            System.out.println(p);
        }
    }
}