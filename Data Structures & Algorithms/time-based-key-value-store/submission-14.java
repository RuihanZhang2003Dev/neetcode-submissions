class Pair<K, V> {
    K key;
    V value;

    public Pair(K k, V v) {
        key = k;
        value = v;
    }
    public K getKey() {
        return this.key;
    }
    public V getValue() {
        return this.value;
    }
}

class TimeMap {
    /*
    idea: use hashmap since it is key value map, value being another hashmap
    */
    Map<String, List<Pair<Integer, String>>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if (!map.containsKey(key)) map.put(key, new ArrayList<>());
        map.get(key).add(new Pair(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        // binary search on timestamps, if the timestamp does not exist, then go left, otherwise record
        // this one, then go right
        if (!map.containsKey(key)) return "";
        int left = 0; int right = map.get(key).size() -1; String best= new String();

        while (left <= right) {
            int mid = left + ((right - left) /2);
            if (map.get(key).get(mid).getKey() <= timestamp) {
                best = map.get(key).get(mid).getValue();
                left = mid +1;
            }
            else right = mid -1;
        }
        return best;

    }
}
