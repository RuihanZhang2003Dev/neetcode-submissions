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
    idea: use hashmap since it is key value map, value being list of pair, since the timestamp is 
    strictly increasing, allowing binary search for get
    */
    Map<String, List<Pair<Integer, String>>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if (!map.containsKey(key)) map.put(key, new ArrayList<>());
        map.get(key).add(new Pair<Integer, String>(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        // binary search on timestamps, if the timestamp does not exist, then go left, otherwise record
        // this one, then go right
        if (!map.containsKey(key)) return "";
        List<Pair<Integer, String>> curList = map.get(key);
        int left = 0; int right = curList.size() -1; String best= new String();

        while (left <= right) {
            int mid = left + ((right - left) /2);
            Pair<Integer, String> curP = curList.get(mid);
            if (curP.getKey() <= timestamp) {
                best = curP.getValue();
                left = mid +1;
            }
            else right = mid -1;
        }
        return best;

    }
}
