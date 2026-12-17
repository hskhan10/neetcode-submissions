class LRUCache {

    private static class Node {
        int key, value;
        Node next, prev;

        Node (int inputKey, int inputVal) {
            key = inputKey;
            value = inputVal;
        }
    }

    // Dummy nodes
    private final Node head = new Node(0, 0);
    private final Node tail = new Node(0, 0);

    private final int maxCapacity;

    HashMap<Integer, Node> map = new HashMap<>();

    public LRUCache(int capacity) {
        this.maxCapacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    private void addFirst(Node node) {
        // First connect newly added node
        node.next = head.next;
        node.prev = head;

        // Update existing head and tail connections
        head.next.prev = node;
        head.next = node;
    }

    private void removeNode(Node node) {
        node.next.prev = node.prev;
        node.prev.next = node.next;
    }
    
    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        // Detatch from tail/curPosition and attach to head
        removeNode(node);
        addFirst(node);

        return node.value;
    }
    
    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node existingNode = map.get(key);
            // Update value 
            existingNode.value = value;
            // Detatch from tail/curPosition and attach to head
            removeNode(existingNode);
            addFirst(existingNode);
            return;
        }

        Node node = new Node(key, value);
        map.put(key, node);
        addFirst(node);
        if (map.size() > maxCapacity) {
            map.remove(tail.prev.key);
            removeNode(tail.prev);
        } 
    }
}
