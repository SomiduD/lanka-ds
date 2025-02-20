package lk.cs.ds;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MinHeapTest {

    @Test
    void testHeapSortOrder() {
        MinHeap<Integer> distancesKm = new MinHeap<>();
        int[] inputs = {115, 42, 205, 18, 76, 18, 3, 99};
        for (int d : inputs) {
            distancesKm.insert(d);
        }

        assertEquals(8, distancesKm.size());
        assertEquals(3, distancesKm.peek());

        int[] expected = {3, 18, 18, 42, 76, 99, 115, 205};
        for (int exp : expected) {
            assertEquals(exp, distancesKm.extractMin());
        }
        assertTrue(distancesKm.isEmpty());
    }

    @Test
    void testEmptyHeapThrows() {
        MinHeap<String> heap = new MinHeap<>();
        assertThrows(IllegalStateException.class, heap::peek);
        assertThrows(IllegalStateException.class, heap::extractMin);
    }
}
