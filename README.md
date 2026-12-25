# Lanka-DS — Java Data Structures From Scratch

A Java data structures library built from scratch without using `java.util` collections in any implementation. I made this as a 2nd-year CS fundamentals project to practice OOP, generics, memory/resizing tradeoffs, and algorithm complexity — with Sri Lankan examples in the tests (Colombo–Kandy train stops, canteen queues, student index numbers, and a Sri Lankan highway network for Dijkstra's algorithm).

## What's Inside (`lk.cs.ds`)

| Structure | Implementation Details |
| :--- | :--- |
| `MyArrayList<T>` | Dynamic array with 2x resizing and manual array copying |
| `MyLinkedList<T>` | Doubly linked list with head/tail traversal optimization |
| `MyHashMap<K, V>` | Separate chaining hash table, 0.75 load factor resize, null-key support |
| `MyStack<T>` | LIFO stack backed by `MyArrayList` |
| `MyQueue<T>` | Circular array FIFO queue with wrap-around growth |
| `BinarySearchTree<T>` | Insert, search, 3-case delete, min/max, height, in/pre/post-order traversals |
| `MinHeap<T>` | Binary min-heap (`siftUp` / `siftDown`) backed by `MyArrayList` |
| `WeightedGraph<T>` | Adjacency list using `MyHashMap` + `MyArrayList`, with **BFS**, **DFS**, **Dijkstra**, and shortest path reconstruction |

## Time Complexity Summary

| Structure | Insert / Add | Search / Access | Delete / Remove |
| :--- | :--- | :--- | :--- |
| `MyArrayList` | O(1) amortized (end), O(n) middle | O(1) by index, O(n) search | O(n) |
| `MyLinkedList` | O(1) head/tail, O(n) middle | O(n) | O(1) head/tail, O(n) middle |
| `MyHashMap` | O(1) avg, O(n) worst | O(1) avg, O(n) worst | O(1) avg, O(n) worst |
| `MyStack` | O(1) amortized (`push`) | O(1) (`peek`) | O(1) (`pop`) |
| `MyQueue` | O(1) amortized (`enqueue`) | O(1) (`peek`) | O(1) (`dequeue`) |
| `BinarySearchTree` | O(log n) avg, O(n) skewed | O(log n) avg, O(n) skewed | O(log n) avg, O(n) skewed |
| `MinHeap` | O(log n) | O(1) (`peek`) | O(log n) (`extractMin`) |
| `WeightedGraph` | O(1) avg (`addEdge`) | BFS/DFS: O(V + E) | Dijkstra: O((V + E) log V) |

## Benchmark Results (Custom vs `java.util`)

Measured using `lk.cs.ds.bench.BenchmarkRunner` after a JVM warmup pass (lower is better):

| Operation | Custom (ms) | `java.util` (ms) |
| :--- | ---: | ---: |
| ArrayList append (100,000) | 18.01 | 10.10 |
| ArrayList random get (100,000) | 8.66 | 4.62 |
| LinkedList addFirst (50,000) | 16.19 | 8.24 |
| HashMap put (100,000) | 37.24 | 54.75 |
| HashMap get (100,000) | 8.54 | 7.15 |
| Stack push + pop (100,000) | 28.11 | 14.03 |
| Queue enqueue + dequeue (100,000) | 24.19 | 62.93 |
| BST vs `TreeSet` insert + search (50,000 random) | 73.67 | 87.46 |
| MinHeap vs `PriorityQueue` insert + extract (100,000) | 165.87 | 132.10 |
| Graph Dijkstra (1,000 vertices, 5,000 edges) | 26.38 | N/A |

### Notes from the benchmarks
- **`MyArrayList` vs `java.util.ArrayList`**: `java.util.ArrayList` is faster on resize because it uses native `System.arraycopy`, while mine copies elements in a plain `for` loop.
- **`MyHashMap` vs `java.util.HashMap`**: Simple separate chaining keeps `put` and `get` very close to `java.util.HashMap` on evenly distributed keys, though `java.util.HashMap` handles heavy hash collisions better by converting long chains into red-black trees.
- **`BinarySearchTree` vs `TreeSet`**: On random inputs my unbalanced BST is slightly faster because it skips Red-Black Tree rotations, but if you insert sorted data it will degrade to O(n) height while `TreeSet` stays O(log n).
- **`MinHeap` vs `PriorityQueue`**: `PriorityQueue` works directly on a raw `Object[]`, whereas my `MinHeap` wraps `MyArrayList` which adds extra bounds checks and method calls.

## Sri Lanka Road Network Example (Dijkstra)

In `WeightedGraphTest`, Dijkstra's algorithm runs on a weighted graph of major Sri Lankan cities (`Colombo`, `Kandy`, `Galle`, `Matara`, `Kurunegala`, `Anuradhapura`, `Jaffna`, `Trincomalee`, `Nuwara Eliya`, `Ratnapura`):

```text
Colombo -> Jaffna shortest path: [Colombo, Kurunegala, Anuradhapura, Jaffna] (401 km)
Colombo -> Nuwara Eliya: 191 km (via Kandy, faster than 209 km via Ratnapura)
Colombo -> Trincomalee: 289 km (via Kandy, faster than 311 km via Anuradhapura)
```

## How to Run (Zero Paid Tools / No Maven Needed)

Everything runs with just a JDK and the included JUnit 5 standalone console JAR (`lib/junit-platform-console-standalone-1.11.4.jar`).

**Run the interactive CLI demo:**
```powershell
.\run-demo.ps1
```

**Run all 21 JUnit 5 tests:**
```powershell
.\run-tests.ps1
```

**Run benchmarks:**
```powershell
.\run-bench.ps1
```

## Project Structure

```text
├── lib/
│   └── junit-platform-console-standalone-1.11.4.jar
├── src/
│   ├── main/java/lk/cs/ds/
│   │   ├── MyArrayList.java
│   │   ├── MyLinkedList.java
│   │   ├── MyHashMap.java
│   │   ├── MyStack.java
│   │   ├── MyQueue.java
│   │   ├── BinarySearchTree.java
│   │   ├── MinHeap.java
│   │   ├── WeightedGraph.java
│   │   ├── bench/BenchmarkRunner.java
│   │   └── demo/DemoMain.java
│   └── test/java/lk/cs/ds/
│       ├── MyArrayListTest.java
│       ├── MyLinkedListTest.java
│       ├── MyHashMapTest.java
│       ├── MyStackQueueTest.java
│       ├── BinarySearchTreeTest.java
│       ├── MinHeapTest.java
│       └── WeightedGraphTest.java
├── run-demo.ps1
├── run-tests.ps1
├── run-bench.ps1
└── README.md
```
