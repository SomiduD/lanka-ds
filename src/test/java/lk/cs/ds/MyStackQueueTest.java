package lk.cs.ds;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyStackQueueTest {

    @Test
    void testStackLifoOrder() {
        MyStack<String> undoStack = new MyStack<>();
        undoStack.push("open lab2.java");
        undoStack.push("edit MyHashMap");
        undoStack.push("fix null check");

        assertEquals(3, undoStack.size());
        assertEquals("fix null check", undoStack.peek());
        assertEquals("fix null check", undoStack.pop());
        assertEquals("edit MyHashMap", undoStack.pop());
        assertEquals("open lab2.java", undoStack.pop());
        assertTrue(undoStack.isEmpty());
        assertThrows(IllegalStateException.class, undoStack::pop);
    }

    @Test
    void testQueueFifoAndWrapAround() {
        MyQueue<String> canteenQueue = new MyQueue<>();
        canteenQueue.enqueue("Kasun");
        canteenQueue.enqueue("Nimal");
        canteenQueue.enqueue("Kavindi");

        assertEquals("Kasun", canteenQueue.peek());
        assertEquals("Kasun", canteenQueue.dequeue());
        assertEquals("Nimal", canteenQueue.dequeue());

        // add enough items to force circular wrap and grow
        for (int i = 1; i <= 30; i++) {
            canteenQueue.enqueue("Student-" + i);
        }
        assertEquals(31, canteenQueue.size());
        assertEquals("Kavindi", canteenQueue.dequeue());
        assertEquals("Student-1", canteenQueue.dequeue());
    }

    @Test
    void testEmptyQueueThrows() {
        MyQueue<Integer> q = new MyQueue<>();
        assertTrue(q.isEmpty());
        assertThrows(IllegalStateException.class, q::dequeue);
        assertThrows(IllegalStateException.class, q::peek);
    }
}
