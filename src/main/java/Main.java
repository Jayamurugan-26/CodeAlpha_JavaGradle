import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> students = new ArrayList<>();

        students.add("Arun");
        students.add("Kumar");
        students.add("Priya");

        System.out.println("================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");

        System.out.println("\nStudent Details:");

        for (String student : students) {
            System.out.println("- " + student);
        }

        System.out.println("\nTotal Students: " + students.size());
    }
}
