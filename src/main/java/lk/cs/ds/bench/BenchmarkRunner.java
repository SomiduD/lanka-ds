package lk.cs.ds.bench;

import lk.cs.ds.*;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.TreeSet;

// compares our custom implementations against java.util equivalents
public class BenchmarkRunner {

    private static final int N = 100_000;
    private static final int LIST_MID_N = 50_000;
    private static final int TREE_N = 50_000;

    public static void main(String[] args) {
        System.out.println("Warming up JVM...");
        warmup();

        System.out.println("\n=== Java Data Structures Benchmark (ms, lower is better) ===");
        System.out.printf("%-32s | %12s | %12s%n", "Operation", "Custom (ms)", "java.util (ms)");
        System.out.println("---------------------------------+--------------+---------------");

        benchArrayListAppend();
        benchArrayListRandomGet();
        benchLinkedListAddFirst();
        benchHashMapPut();
        benchHashMapGet();
        benchStackPushPop();
        benchQueueEnqueueDequeue();
        benchBstInsertSearch();
        benchMinHeapInsertExtract();
        benchGraphDijkstra();
    }

    private static void warmup() {
        MyArrayList<Integer> a = new MyArrayList<>();
        ArrayList<Integer> b = new ArrayList<>();
        MyHashMap<Integer, Integer> m = new MyHashMap<>();
        HashMap<Integer, Integer> jm = new HashMap<>();
        for (int i = 0; i < 20_000; i++) {
            a.add(i);
            b.add(i);
            m.put(i, i);
            jm.put(i, i);
        }
    }

    private static double toMs(long nanos) {
        return nanos / 1_000_000.0;
    }

    private static void printRow(String label, long customNs, long stdNs) {
        System.out.printf("%-32s | %12.2f | %12.2f%n", label, toMs(customNs), toMs(stdNs));
    }

    private static void benchArrayListAppend() {
        long t1 = System.nanoTime();
        MyArrayList<Integer> mine = new MyArrayList<>();
        for (int i = 0; i < N; i++) {
            mine.add(i);
        }
        long customNs = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        ArrayList<Integer> std = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            std.add(i);
        }
        long stdNs = System.nanoTime() - t2;

        printRow("ArrayList append (" + N + ")", customNs, stdNs);
    }

    private static void benchArrayListRandomGet() {
        MyArrayList<Integer> mine = new MyArrayList<>();
        ArrayList<Integer> std = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            mine.add(i);
            std.add(i);
        }
        int[] indices = new int[N];
        Random rng = new Random(42);
        for (int i = 0; i < N; i++) {
            indices[i] = rng.nextInt(N);
        }

        long sum1 = 0;
        long t1 = System.nanoTime();
        for (int idx : indices) {
            sum1 += mine.get(idx);
        }
        long customNs = System.nanoTime() - t1;

        long sum2 = 0;
        long t2 = System.nanoTime();
        for (int idx : indices) {
            sum2 += std.get(idx);
        }
        long stdNs = System.nanoTime() - t2;

        if (sum1 != sum2) throw new AssertionError("Mismatch");
        printRow("ArrayList random get (" + N + ")", customNs, stdNs);
    }

    private static void benchLinkedListAddFirst() {
        long t1 = System.nanoTime();
        MyLinkedList<Integer> mine = new MyLinkedList<>();
        for (int i = 0; i < LIST_MID_N; i++) {
            mine.addFirst(i);
        }
        long customNs = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        LinkedList<Integer> std = new LinkedList<>();
        for (int i = 0; i < LIST_MID_N; i++) {
            std.addFirst(i);
        }
        long stdNs = System.nanoTime() - t2;

        printRow("LinkedList addFirst (" + LIST_MID_N + ")", customNs, stdNs);
    }

    private static void benchHashMapPut() {
        long t1 = System.nanoTime();
        MyHashMap<Integer, Integer> mine = new MyHashMap<>();
        for (int i = 0; i < N; i++) {
            mine.put(i, i * 3);
        }
        long customNs = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        HashMap<Integer, Integer> std = new HashMap<>();
        for (int i = 0; i < N; i++) {
            std.put(i, i * 3);
        }
        long stdNs = System.nanoTime() - t2;

        printRow("HashMap put (" + N + ")", customNs, stdNs);
    }

    private static void benchHashMapGet() {
        MyHashMap<Integer, Integer> mine = new MyHashMap<>();
        HashMap<Integer, Integer> std = new HashMap<>();
        for (int i = 0; i < N; i++) {
            mine.put(i, i * 3);
            std.put(i, i * 3);
        }

        long sum1 = 0;
        long t1 = System.nanoTime();
        for (int i = 0; i < N; i++) {
            sum1 += mine.get(i);
        }
        long customNs = System.nanoTime() - t1;

        long sum2 = 0;
        long t2 = System.nanoTime();
        for (int i = 0; i < N; i++) {
            sum2 += std.get(i);
        }
        long stdNs = System.nanoTime() - t2;

        if (sum1 != sum2) throw new AssertionError("Mismatch");
        printRow("HashMap get (" + N + ")", customNs, stdNs);
    }

    private static void benchStackPushPop() {
        long t1 = System.nanoTime();
        MyStack<Integer> mine = new MyStack<>();
        for (int i = 0; i < N; i++) mine.push(i);
        for (int i = 0; i < N; i++) mine.pop();
        long customNs = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        ArrayDeque<Integer> std = new ArrayDeque<>();
        for (int i = 0; i < N; i++) std.push(i);
        for (int i = 0; i < N; i++) std.pop();
        long stdNs = System.nanoTime() - t2;

        printRow("Stack push+pop (" + N + ")", customNs, stdNs);
    }

    private static void benchQueueEnqueueDequeue() {
        long t1 = System.nanoTime();
        MyQueue<Integer> mine = new MyQueue<>();
        for (int i = 0; i < N; i++) mine.enqueue(i);
        for (int i = 0; i < N; i++) mine.dequeue();
        long customNs = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        ArrayDeque<Integer> std = new ArrayDeque<>();
        for (int i = 0; i < N; i++) std.offer(i);
        for (int i = 0; i < N; i++) std.poll();
        long stdNs = System.nanoTime() - t2;

        printRow("Queue enq+deq (" + N + ")", customNs, stdNs);
    }

    private static void benchBstInsertSearch() {
        // random keys so unbalanced BST stays roughly O(log n)
        Random rng = new Random(99);
        int[] keys = new int[TREE_N];
        for (int i = 0; i < TREE_N; i++) {
            keys[i] = rng.nextInt(TREE_N * 10);
        }

        long t1 = System.nanoTime();
        BinarySearchTree<Integer> mine = new BinarySearchTree<>();
        for (int k : keys) mine.insert(k);
        int found1 = 0;
        for (int k : keys) if (mine.contains(k)) found1++;
        long customNs = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        TreeSet<Integer> std = new TreeSet<>();
        for (int k : keys) std.add(k);
        int found2 = 0;
        for (int k : keys) if (std.contains(k)) found2++;
        long stdNs = System.nanoTime() - t2;

        if (found1 != found2) throw new AssertionError("Mismatch");
        printRow("BST vs TreeSet ins+find (" + TREE_N + ")", customNs, stdNs);
    }

    private static void benchMinHeapInsertExtract() {
        Random rng = new Random(7);
        int[] vals = new int[N];
        for (int i = 0; i < N; i++) {
            vals[i] = rng.nextInt(1_000_000);
        }

        long t1 = System.nanoTime();
        MinHeap<Integer> mine = new MinHeap<>();
        for (int v : vals) mine.insert(v);
        while (!mine.isEmpty()) mine.extractMin();
        long customNs = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        PriorityQueue<Integer> std = new PriorityQueue<>();
        for (int v : vals) std.offer(v);
        while (!std.isEmpty()) std.poll();
        long stdNs = System.nanoTime() - t2;

        printRow("MinHeap vs PQ ins+ext (" + N + ")", customNs, stdNs);
    }

    private static void benchGraphDijkstra() {
        // 1,000 nodes, ~5,000 edges
        int nodes = 1_000;
        Random rng = new Random(2025);
        WeightedGraph<Integer> g = new WeightedGraph<>();
        for (int i = 0; i < nodes; i++) {
            g.addVertex(i);
        }
        for (int i = 0; i < nodes; i++) {
            for (int e = 0; e < 5; e++) {
                int target = rng.nextInt(nodes);
                int w = 1 + rng.nextInt(100);
                g.addDirectedEdge(i, target, w);
            }
        }

        long t1 = System.nanoTime();
        MyHashMap<Integer, Integer> dist = g.dijkstra(0);
        long customNs = System.nanoTime() - t1;

        System.out.printf("%-32s | %12.2f | %12s (reached %d nodes)%n",
                "Graph Dijkstra (1k V, 5k E)", toMs(customNs), "N/A", dist.size());
    }
}
