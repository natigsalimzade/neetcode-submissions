class LRUCache {
    private static class Node {
        int key, val;
        Node prev, next;
        Node(int key, int val) { this.key = key; this.val = val; }
    }

    private final int capacity;
    private final Map<Integer, Node> map = new HashMap<>();
    private final Node head = new Node(0, 0);   // dummy: least recently used side
    private final Node tail = new Node(0, 0);   // dummy: most recently used side

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) return -1;
        remove(node);
        addToEnd(node);                 // mark as most recently used
        return node.val;
    }

    public void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) {             // update existing key
            node.val = value;
            remove(node);
            addToEnd(node);
            return;
        }
        if (map.size() == capacity) {   // evict the least recently used
            Node lru = head.next;
            remove(lru);
            map.remove(lru.key);        // that's why the node stores its key
        }
        Node fresh = new Node(key, value);
        addToEnd(fresh);
        map.put(key, fresh);
    }

    private void remove(Node n) {       // O(1) thanks to prev
        n.prev.next = n.next;
        n.next.prev = n.prev;
    }

    private void addToEnd(Node n) {     // insert right before the tail dummy
        n.prev = tail.prev;
        n.next = tail;
        tail.prev.next = n;
        tail.prev = n;
    }
}
