package lk.cs.ds;

public class MyHashMap<K, V> {
    private static final int INITIAL_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

    private static class Entry<K, V> {
        final K key;
        V value;
        Entry<K, V> next;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private Entry<K, V>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        this.buckets = new Entry[INITIAL_CAPACITY];
        this.size = 0;
    }

    @SuppressWarnings("unchecked")
    public MyHashMap(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be > 0");
        }
        this.buckets = new Entry[capacity];
        this.size = 0;
    }

    private int bucketIndex(K key, int capacity) {
        if (key == null) {
            return 0;
        }
        // mask sign bit so negative hashcodes don't crash array indexing
        return (key.hashCode() & 0x7fffffff) % capacity;
    }

    private boolean keysEqual(K a, K b) {
        return a == null ? b == null : a.equals(b);
    }

    public V put(K key, V value) {
        if ((double) (size + 1) / buckets.length > LOAD_FACTOR) {
            resize();
        }
        int idx = bucketIndex(key, buckets.length);
        Entry<K, V> curr = buckets[idx];
        while (curr != null) {
            if (keysEqual(curr.key, key)) {
                V old = curr.value;
                curr.value = value;
                return old;
            }
            curr = curr.next;
        }
        Entry<K, V> newEntry = new Entry<>(key, value);
        newEntry.next = buckets[idx];
        buckets[idx] = newEntry;
        size++;
        return null;
    }

    public V get(K key) {
        int idx = bucketIndex(key, buckets.length);
        Entry<K, V> curr = buckets[idx];
        while (curr != null) {
            if (keysEqual(curr.key, key)) {
                return curr.value;
            }
            curr = curr.next;
        }
        return null;
    }

    public V getOrDefault(K key, V defaultValue) {
        int idx = bucketIndex(key, buckets.length);
        Entry<K, V> curr = buckets[idx];
        while (curr != null) {
            if (keysEqual(curr.key, key)) {
                return curr.value;
            }
            curr = curr.next;
        }
        return defaultValue;
    }

    public boolean containsKey(K key) {
        int idx = bucketIndex(key, buckets.length);
        Entry<K, V> curr = buckets[idx];
        while (curr != null) {
            if (keysEqual(curr.key, key)) {
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public V remove(K key) {
        int idx = bucketIndex(key, buckets.length);
        Entry<K, V> curr = buckets[idx];
        Entry<K, V> prev = null;
        while (curr != null) {
            if (keysEqual(curr.key, key)) {
                if (prev == null) {
                    buckets[idx] = curr.next;
                } else {
                    prev.next = curr.next;
                }
                size--;
                return curr.value;
            }
            prev = curr;
            curr = curr.next;
        }
        return null;
    }

    public MyArrayList<K> keys() {
        MyArrayList<K> result = new MyArrayList<>();
        for (Entry<K, V> head : buckets) {
            Entry<K, V> curr = head;
            while (curr != null) {
                result.add(curr.key);
                curr = curr.next;
            }
        }
        return result;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @SuppressWarnings("unchecked")
    public void clear() {
        buckets = new Entry[INITIAL_CAPACITY];
        size = 0;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        int newCap = buckets.length * 2;
        Entry<K, V>[] newBuckets = new Entry[newCap];
        for (Entry<K, V> head : buckets) {
            Entry<K, V> curr = head;
            while (curr != null) {
                Entry<K, V> next = curr.next;
                int newIdx = bucketIndex(curr.key, newCap);
                curr.next = newBuckets[newIdx];
                newBuckets[newIdx] = curr;
                curr = next;
            }
        }
        buckets = newBuckets;
    }
}
