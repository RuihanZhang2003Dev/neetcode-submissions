class MyHashSet {

    /*
    idea: use a list, it has contain, it has add, we only need remove 
    */
    boolean[] has;

    public MyHashSet() {
        has = new boolean[1000001];
    }
    
    public void add(int key) {
        has[key] = true;
    }
    
    public void remove(int key) {
        has[key] = false;
    }
    
    public boolean contains(int key) {
        return has[key];
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */