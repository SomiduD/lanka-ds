package lk.cs.ds.demo;

import lk.cs.ds.*;

// quick CLI demo for showing off all custom structures without java.util collections
public class DemoMain {

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("   LANKA-DS: Java Data Structures Built From Scratch");
        System.out.println("====================================================\n");

        demoLinearStructures();
        demoHashMap();
        demoTreeAndHeap();
        demoSriLankaGraph();

        System.out.println("\nDemo complete! Zero java.util collections used.");
    }

    private static void demoLinearStructures() {
        System.out.println("[1] MyArrayList, MyLinkedList, MyStack & MyQueue");
        MyArrayList<String> foods = new MyArrayList<>();
        foods.add("Kottu");
        foods.add("Hoppers");
        foods.add("Pol Roti");
        foods.add("Kiribath");
        System.out.println("  Kade menu (ArrayList): " + foods);

        MyLinkedList<String> train = new MyLinkedList<>();
        train.addLast("Colombo Fort");
        train.addLast("Ragama");
        train.addLast("Polgahawela");
        train.addLast("Peradeniya");
        train.addLast("Kandy");
        System.out.println("  Udarata Menike stops (LinkedList): " + train);

        MyStack<String> undo = new MyStack<>();
        undo.push("open MyHashMap.java");
        undo.push("add resize()");
        undo.push("fix null key bug");
        System.out.println("  Top of undo stack: " + undo.pop());

        MyQueue<String> canteen = new MyQueue<>();
        canteen.enqueue("Kasun");
        canteen.enqueue("Kavindi");
        canteen.enqueue("Dilshan");
        System.out.println("  First served at uni canteen (Queue): " + canteen.dequeue());
        System.out.println();
    }

    private static void demoHashMap() {
        System.out.println("[2] MyHashMap (Separate Chaining)");
        MyHashMap<String, Double> gpa = new MyHashMap<>();
        gpa.put("220001A", 3.72);
        gpa.put("220002B", 3.91);
        gpa.put("220003C", 3.48);
        System.out.println("  GPA for 220002B: " + gpa.get("220002B"));
        System.out.println("  Total students stored: " + gpa.size());
        System.out.println();
    }

    private static void demoTreeAndHeap() {
        System.out.println("[3] BinarySearchTree & MinHeap");
        BinarySearchTree<Integer> marks = new BinarySearchTree<>();
        int[] scores = {68, 45, 88, 32, 74, 95, 52};
        for (int s : scores) marks.insert(s);
        System.out.println("  CS204 marks sorted (BST in-order): " + marks.inOrder());
        System.out.println("  Min: " + marks.findMin() + ", Max: " + marks.findMax() + ", Height: " + marks.height());

        MinHeap<Integer> rideKm = new MinHeap<>();
        rideKm.insert(14);
        rideKm.insert(3);
        rideKm.insert(9);
        rideKm.insert(1);
        System.out.print("  Closest tuk-tuk distances (MinHeap): ");
        while (!rideKm.isEmpty()) {
            System.out.print(rideKm.extractMin() + "km ");
        }
        System.out.println("\n");
    }

    private static void demoSriLankaGraph() {
        System.out.println("[4] WeightedGraph - Sri Lanka Road Network (BFS, DFS & Dijkstra)");
        WeightedGraph<String> sl = new WeightedGraph<>();
        sl.addEdge("Colombo", "Galle", 119);
        sl.addEdge("Galle", "Matara", 45);
        sl.addEdge("Colombo", "Kurunegala", 94);
        sl.addEdge("Kurunegala", "Kandy", 42);
        sl.addEdge("Colombo", "Kandy", 115);
        sl.addEdge("Kandy", "Nuwara Eliya", 76);
        sl.addEdge("Colombo", "Ratnapura", 101);
        sl.addEdge("Ratnapura", "Nuwara Eliya", 108);
        sl.addEdge("Kurunegala", "Anuradhapura", 112);
        sl.addEdge("Anuradhapura", "Jaffna", 195);
        sl.addEdge("Anuradhapura", "Trincomalee", 105);
        sl.addEdge("Kandy", "Trincomalee", 174);

        System.out.println("  BFS from Colombo: " + sl.bfs("Colombo"));
        System.out.println("  DFS from Colombo: " + sl.dfs("Colombo"));

        MyHashMap<String, Integer> dist = sl.dijkstra("Colombo");
        String[] targets = {"Kandy", "Matara", "Nuwara Eliya", "Trincomalee", "Jaffna"};
        System.out.println("  Shortest routes from Colombo (Dijkstra):");
        for (String city : targets) {
            MyArrayList<String> path = sl.shortestPath("Colombo", city);
            System.out.printf("    -> %-13s : %3d km  %s%n", city, dist.get(city), path);
        }
    }
}
