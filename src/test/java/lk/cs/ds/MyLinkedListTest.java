package lk.cs.ds;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyLinkedListTest {

    @Test
    void testTrainRouteAddFirstAndLast() {
        MyLinkedList<String> route = new MyLinkedList<>();
        route.addLast("Maradana");
        route.addLast("Ragama");
        route.addFirst("Colombo Fort");
        route.addLast("Kandy");

        assertEquals(4, route.size());
        assertEquals("Colombo Fort", route.getFirst());
        assertEquals("Kandy", route.getLast());
        assertEquals("Ragama", route.get(2));
    }

    @Test
    void testInsertAndRemoveMiddle() {
        MyLinkedList<String> stops = new MyLinkedList<>();
        stops.add("Fort");
        stops.add("Gampaha");
        stops.add("Peradeniya");
        stops.add(2, "Polgahawela");

        assertEquals("Polgahawela", stops.get(2));
        assertEquals("Gampaha", stops.remove(1));
        assertEquals(3, stops.size());
        assertTrue(stops.contains("Peradeniya"));
        assertFalse(stops.contains("Gampaha"));
    }

    @Test
    void testRemoveEndsAndEmpty() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(10, list.removeFirst());
        assertEquals(30, list.removeLast());
        assertEquals(20, list.removeFirst());
        assertTrue(list.isEmpty());

        assertThrows(IllegalStateException.class, list::removeFirst);
        assertThrows(IllegalStateException.class, list::removeLast);
    }
}
