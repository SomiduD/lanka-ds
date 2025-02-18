package lk.cs.ds;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {

    @Test
    void testInsertSearchAndTraversals() {
        BinarySearchTree<Integer> marks = new BinarySearchTree<>();
        int[] vals = {65, 42, 85, 30, 55, 72, 91};
        for (int v : vals) {
            assertTrue(marks.insert(v));
        }
        // duplicate should return false
        assertFalse(marks.insert(65));

        assertEquals(7, marks.size());
        assertEquals(30, marks.findMin());
        assertEquals(91, marks.findMax());
        assertEquals(2, marks.height());
        assertTrue(marks.contains(55));
        assertFalse(marks.contains(100));

        MyArrayList<Integer> sorted = marks.inOrder();
        int[] expected = {30, 42, 55, 65, 72, 85, 91};
        assertEquals(expected.length, sorted.size());
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], sorted.get(i));
        }
    }

    @Test
    void testDeleteAllThreeCases() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        int[] vals = {50, 30, 70, 20, 40, 60, 80};
        for (int v : vals) {
            bst.insert(v);
        }

        // leaf node
        assertTrue(bst.delete(20));
        assertFalse(bst.contains(20));

        // 1 child node (30 now only has 40)
        assertTrue(bst.delete(30));
        assertFalse(bst.contains(30));
        assertTrue(bst.contains(40));

        // 2 children node (root 50)
        assertTrue(bst.delete(50));
        assertFalse(bst.contains(50));
        assertEquals(4, bst.size());

        MyArrayList<Integer> inOrder = bst.inOrder();
        assertEquals("[40, 60, 70, 80]", inOrder.toString());
    }
}
