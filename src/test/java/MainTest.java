import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class MainTest {

    @Test
    void testStudentListCount() {
        List<String> students = new ArrayList<>();

        students.add("Arun");
        students.add("Kumar");
        students.add("Priya");

        assertEquals(3, students.size());
    }

    @Test
    void testStudentName() {
        List<String> students = new ArrayList<>();

        students.add("Arun");

        assertEquals("Arun", students.get(0));
    }
}