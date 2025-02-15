package lk.cs.ds;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyHashMapTest {

    @Test
    void testPutGetAndUpdate() {
        MyHashMap<String, String> students = new MyHashMap<>();
        students.put("220001A", "Kasun Perera");
        students.put("220002B", "Kavindi Silva");
        students.put("220003C", "Dilshan Fernando");

        assertEquals(3, students.size());
        assertEquals("Kavindi Silva", students.get("220002B"));
        assertTrue(students.containsKey("220001A"));
        assertNull(students.get("229999Z"));

        // update existing key
        String old = students.put("220001A", "Kasun Bandara");
        assertEquals("Kasun Perera", old);
        assertEquals("Kasun Bandara", students.get("220001A"));
        assertEquals(3, students.size());
    }

    @Test
    void testResizeAndCollisions() {
        MyHashMap<String, Integer> marks = new MyHashMap<>(4);
        for (int i = 0; i < 100; i++) {
            marks.put("CS-" + i, i * 2);
        }
        assertEquals(100, marks.size());
        for (int i = 0; i < 100; i++) {
            assertEquals(i * 2, marks.get("CS-" + i));
        }
    }

    @Test
    void testRemoveAndNullKey() {
        MyHashMap<String, Double> gpa = new MyHashMap<>();
        gpa.put("Tharushi", 3.85);
        gpa.put("Nimal", 3.40);
        gpa.put(null, 0.0);

        assertEquals(0.0, gpa.get(null));
        assertEquals(3.40, gpa.remove("Nimal"));
        assertFalse(gpa.containsKey("Nimal"));
        assertNull(gpa.remove("Nimal"));
        assertEquals(2, gpa.size());
    }
}
