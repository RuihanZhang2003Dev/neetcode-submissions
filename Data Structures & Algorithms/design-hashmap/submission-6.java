class Pair<K, V> {
    K key;
    V value;

    public Pair(K k, V v) {
        key = k;
        value = v;
    }
}
class MyHashMap {

    // idea: use an arraylist
    List<Pair<Integer, Integer>> pairs;    
    
    public MyHashMap() {
        pairs = new ArrayList<>();
    }
    
    public void put(int key, int value) {
        // check if added
        boolean added = false;
        for (Pair<Integer, Integer> p : pairs) {
            if (p.key == key) {
                p.value= value;
                added = true;
                break;
            }
        }
        if (!added) {
            pairs.add(new Pair(key, value));
        }
    }
    
    public int get(int key) {
        for (Pair<Integer, Integer> p: pairs) {
            if (p.key == key) return p.value;
        }
        return -1;
    }
    
    public void remove(int key) {
        for (int i = 0; i< pairs.size(); i++) {
            if (pairs.get(i).key == key) {
                pairs.remove(i);
                break;
            }
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */