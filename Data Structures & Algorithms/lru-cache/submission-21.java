/*
idea: have a node class for doubly linked list, we need a hashcache so that get and put is O(1), but 
hashcache does not keep order, it is random access, hence we use doubly linked list to keep order, to remove the least recently used node, we remove the left most one, and to insert we add the right most
side
*/
class Node {
    Node left;
    Node right;
    int key;
    int val;

    public Node() {}
    public Node(int k, int v) {
        key = k;
        val = v;
    }
}
class LRUCache {
    Map<Integer, Node> cache;
    Node dummyLeft;
    Node dummyRight;
    int cap;

    public LRUCache(int capacity) {
        cache = new HashMap<>();
        dummyLeft = new Node();
        dummyRight = new Node();
        dummyLeft.right = dummyRight;
        dummyRight.left = dummyLeft;
        cap = capacity;
    }
    
    public int get(int key) {
        if (!cache.containsKey(key)) return -1;
        Node n = remove(key);
        insert(n);
        return n.val;
    }
    
    public void put(int key, int value) {
        Node newn = new Node(key, value); 
        if (!cache.containsKey(key)) {
            cache.put(key, newn);
            insert(newn);
            if (cache.size() > cap) {
                int toRemove = removeLRU();
                cache.remove(toRemove);
            }
        }
        else {
            remove(key);
            cache.put(key, newn);
            insert(newn);
        }
        
    }

    // private helper insert and remove for doubly linked list
    private void insert(Node n) {
        Node left = dummyRight.left;
        left.right = n;
        dummyRight.left = n;
        n.left = left;
        n.right = dummyRight;
    }
    
    private int removeLRU() {
        Node toRemove = dummyLeft.right;
        dummyLeft.right= toRemove.right;
        toRemove.right.left = dummyLeft;
        toRemove.right = null;
        return toRemove.key;
    }

    private Node remove(int key) {
        Node toRemove = cache.get(key);
        Node l = toRemove.left;
        Node r = toRemove.right;
        l.right = r;
        r.left = l;
        toRemove.left = null;
        toRemove.right= null;
        return toRemove;
    }
}
