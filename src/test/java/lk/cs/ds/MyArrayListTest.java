package lk.cs.ds;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyArrayListTest {

    @Test
    void testAddGetAndResize() {
        MyArrayList<String> menu = new MyArrayList<>(2);
        menu.add("Kottu");
        menu.add("Hoppers");
        menu.add("Pol Roti"); // triggers resize
        menu.add("Kiribath");

        assertEquals(4, menu.size());
        assertEquals("Kottu", menu.get(0));
        assertEquals("Pol Roti", menu.get(2));
        assertTrue(menu.contains("Kiribath"));
        assertFalse(menu.contains("Pizza"));
    }

    @Test
    void testInsertAtIndexAndSet() {
        MyArrayList<String> foods = new MyArrayList<>();
        foods.add("Kottu");
        foods.add("Lamprais");
        foods.add(1, "String Hoppers");

        assertEquals("String Hoppers", foods.get(1));
        assertEquals("Lamprais", foods.get(2));

        String old = foods.set(0, "Cheese Kottu");
        assertEquals("Kottu", old);
        assertEquals("Cheese Kottu", foods.get(0));
    }

    @Test
    void testRemoveAndClear() {
        MyArrayList<Integer> nums = new MyArrayList<>();
        for (int i = 0; i < 25; i++) {
            nums.add(i);
        }
        assertEquals(25, nums.size());
        assertEquals(0, nums.remove(0));
        assertEquals(24, nums.size());
        assertTrue(nums.removeValue(10));
        assertFalse(nums.removeValue(999));

        nums.clear();
        assertTrue(nums.isEmpty());
        assertEquals(0, nums.size());
    }

    @Test
    void testOutOfBoundsThrows() {
        MyArrayList<String> list = new MyArrayList<>();
        list.add("Wade");
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(2));
    }
}
