package lk.cs.ds;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WeightedGraphTest {

    // rough road distances in km between Sri Lankan cities
    private WeightedGraph<String> buildSriLankaGraph() {
        WeightedGraph<String> g = new WeightedGraph<>();
        g.addEdge("Colombo", "Galle", 119);
        g.addEdge("Galle", "Matara", 45);
        g.addEdge("Colombo", "Kurunegala", 94);
        g.addEdge("Kurunegala", "Kandy", 42);
        g.addEdge("Colombo", "Kandy", 115);
        g.addEdge("Kandy", "Nuwara Eliya", 76);
        g.addEdge("Colombo", "Ratnapura", 101);
        g.addEdge("Ratnapura", "Nuwara Eliya", 108);
        g.addEdge("Kurunegala", "Anuradhapura", 112);
        g.addEdge("Anuradhapura", "Jaffna", 195);
        g.addEdge("Anuradhapura", "Trincomalee", 105);
        g.addEdge("Kandy", "Trincomalee", 174);
        return g;
    }

    @Test
    void testBfsAndDfsReachAllCities() {
        WeightedGraph<String> sl = buildSriLankaGraph();
        MyArrayList<String> bfsOrder = sl.bfs("Colombo");
        MyArrayList<String> dfsOrder = sl.dfs("Colombo");

        assertEquals(10, sl.vertexCount());
        assertEquals(10, bfsOrder.size());
        assertEquals(10, dfsOrder.size());
        assertEquals("Colombo", bfsOrder.get(0));
        assertEquals("Colombo", dfsOrder.get(0));
        assertTrue(bfsOrder.contains("Jaffna"));
        assertTrue(dfsOrder.contains("Matara"));
    }

    @Test
    void testDijkstraDistances() {
        WeightedGraph<String> sl = buildSriLankaGraph();
        MyHashMap<String, Integer> dist = sl.dijkstra("Colombo");

        assertEquals(0, dist.get("Colombo"));
        assertEquals(115, dist.get("Kandy"));          // direct 115 < via Kurunegala 136
        assertEquals(164, dist.get("Matara"));         // Colombo -> Galle -> Matara
        assertEquals(191, dist.get("Nuwara Eliya"));   // Colombo -> Kandy -> Nuwara Eliya (191 < 209 via Ratnapura)
        assertEquals(206, dist.get("Anuradhapura"));   // Colombo -> Kurunegala -> Anuradhapura
        assertEquals(401, dist.get("Jaffna"));         // Colombo -> Kurunegala -> Anuradhapura -> Jaffna
        assertEquals(289, dist.get("Trincomalee"));    // Colombo -> Kandy -> Trincomalee (289 < 311 via Anuradhapura)
    }

    @Test
    void testShortestPathReconstruction() {
        WeightedGraph<String> sl = buildSriLankaGraph();
        MyArrayList<String> path = sl.shortestPath("Colombo", "Jaffna");

        assertEquals("[Colombo, Kurunegala, Anuradhapura, Jaffna]", path.toString());
    }

    @Test
    void testDisconnectedVertex() {
        WeightedGraph<String> g = new WeightedGraph<>();
        g.addEdge("Colombo", "Kandy", 115);
        g.addVertex("Delft Island");

        MyHashMap<String, Integer> dist = g.dijkstra("Colombo");
        assertNull(dist.get("Delft Island"));
        assertTrue(g.shortestPath("Colombo", "Delft Island").isEmpty());
    }
}
