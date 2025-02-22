package lk.cs.ds;

public class WeightedGraph<T> {
    public static class Edge<T> {
        public final T to;
        public final int weight;

        public Edge(T to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    // helper pair for priority queue in Dijkstra
    private static class DistNode<T> implements Comparable<DistNode<T>> {
        final T vertex;
        final int dist;

        DistNode(T vertex, int dist) {
            this.vertex = vertex;
            this.dist = dist;
        }

        @Override
        public int compareTo(DistNode<T> other) {
            return Integer.compare(this.dist, other.dist);
        }
    }

    private final MyHashMap<T, MyArrayList<Edge<T>>> adj;

    public WeightedGraph() {
        this.adj = new MyHashMap<>();
    }

    public void addVertex(T v) {
        if (!adj.containsKey(v)) {
            adj.put(v, new MyArrayList<>());
        }
    }

    public void addDirectedEdge(T from, T to, int weight) {
        if (weight < 0) {
            throw new IllegalArgumentException("Negative weights not supported for Dijkstra");
        }
        addVertex(from);
        addVertex(to);
        adj.get(from).add(new Edge<>(to, weight));
    }

    public void addEdge(T a, T b, int weight) {
        addDirectedEdge(a, b, weight);
        addDirectedEdge(b, a, weight);
    }

    public boolean hasVertex(T v) {
        return adj.containsKey(v);
    }

    public int vertexCount() {
        return adj.size();
    }

    public MyArrayList<Edge<T>> neighbors(T v) {
        MyArrayList<Edge<T>> list = adj.get(v);
        if (list == null) {
            return new MyArrayList<>();
        }
        return list;
    }

    public MyArrayList<T> bfs(T start) {
        MyArrayList<T> order = new MyArrayList<>();
        if (!adj.containsKey(start)) {
            return order;
        }
        MyHashMap<T, Boolean> visited = new MyHashMap<>();
        MyQueue<T> queue = new MyQueue<>();

        visited.put(start, true);
        queue.enqueue(start);

        while (!queue.isEmpty()) {
            T curr = queue.dequeue();
            order.add(curr);

            MyArrayList<Edge<T>> edges = adj.get(curr);
            for (int i = 0; i < edges.size(); i++) {
                T next = edges.get(i).to;
                if (!visited.containsKey(next)) {
                    visited.put(next, true);
                    queue.enqueue(next);
                }
            }
        }
        return order;
    }

    public MyArrayList<T> dfs(T start) {
        MyArrayList<T> order = new MyArrayList<>();
        if (!adj.containsKey(start)) {
            return order;
        }
        MyHashMap<T, Boolean> visited = new MyHashMap<>();
        MyStack<T> stack = new MyStack<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            T curr = stack.pop();
            if (visited.containsKey(curr)) {
                continue;
            }
            visited.put(curr, true);
            order.add(curr);

            MyArrayList<Edge<T>> edges = adj.get(curr);
            // push in reverse so first added neighbor gets popped first
            for (int i = edges.size() - 1; i >= 0; i--) {
                T next = edges.get(i).to;
                if (!visited.containsKey(next)) {
                    stack.push(next);
                }
            }
        }
        return order;
    }

    public MyHashMap<T, Integer> dijkstra(T start) {
        MyHashMap<T, Integer> dist = new MyHashMap<>();
        if (!adj.containsKey(start)) {
            return dist;
        }
        MyHashMap<T, Boolean> settled = new MyHashMap<>();
        MinHeap<DistNode<T>> pq = new MinHeap<>();

        dist.put(start, 0);
        pq.insert(new DistNode<>(start, 0));

        while (!pq.isEmpty()) {
            DistNode<T> curr = pq.extractMin();
            if (settled.containsKey(curr.vertex)) {
                continue;
            }
            settled.put(curr.vertex, true);

            MyArrayList<Edge<T>> edges = adj.get(curr.vertex);
            for (int i = 0; i < edges.size(); i++) {
                Edge<T> e = edges.get(i);
                int newDist = curr.dist + e.weight;
                int oldDist = dist.getOrDefault(e.to, Integer.MAX_VALUE);
                if (newDist < oldDist) {
                    dist.put(e.to, newDist);
                    pq.insert(new DistNode<>(e.to, newDist));
                }
            }
        }
        return dist;
    }

    public MyArrayList<T> shortestPath(T start, T target) {
        MyArrayList<T> path = new MyArrayList<>();
        if (!adj.containsKey(start) || !adj.containsKey(target)) {
            return path;
        }
        MyHashMap<T, Integer> dist = new MyHashMap<>();
        MyHashMap<T, T> prev = new MyHashMap<>();
        MyHashMap<T, Boolean> settled = new MyHashMap<>();
        MinHeap<DistNode<T>> pq = new MinHeap<>();

        dist.put(start, 0);
        pq.insert(new DistNode<>(start, 0));

        while (!pq.isEmpty()) {
            DistNode<T> curr = pq.extractMin();
            if (settled.containsKey(curr.vertex)) {
                continue;
            }
            settled.put(curr.vertex, true);
            if (curr.vertex.equals(target)) {
                break;
            }

            MyArrayList<Edge<T>> edges = adj.get(curr.vertex);
            for (int i = 0; i < edges.size(); i++) {
                Edge<T> e = edges.get(i);
                int newDist = curr.dist + e.weight;
                int oldDist = dist.getOrDefault(e.to, Integer.MAX_VALUE);
                if (newDist < oldDist) {
                    dist.put(e.to, newDist);
                    prev.put(e.to, curr.vertex);
                    pq.insert(new DistNode<>(e.to, newDist));
                }
            }
        }

        if (!dist.containsKey(target)) {
            return path;
        }

        // backtrack from target to start using a stack
        MyStack<T> rev = new MyStack<>();
        T step = target;
        while (step != null) {
            rev.push(step);
            step = prev.get(step);
        }
        while (!rev.isEmpty()) {
            path.add(rev.pop());
        }
        return path;
    }
}
