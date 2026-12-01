class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        /*
        idea: record the frequency of each hand, then build a minheap of hands base on its value, then
        build hand of straights in bulk
        */
        int len = hand.length;
        if (len % groupSize != 0) return false;
        Map<Integer, Integer> map= new HashMap<>();

        for (int value: hand) {
            map.put(value, map.getOrDefault(value, 0)+1);
        }

        PriorityQueue<Integer> queue = new PriorityQueue<>();
        for (int key: map.keySet()) {
            queue.offer(key);
        }

        // then remove in bulk
        while (!queue.isEmpty()) {
            int cardVal = queue.poll();
            int cardFreq = map.get(cardVal);
            if (cardFreq <= 0) continue;
            for (int i = cardVal; i< cardVal+ groupSize; i++) {
                if (map.getOrDefault(i, 0) < cardFreq) return false;
                map.put(i, map.get(i) - cardFreq);
            }
        }

        return true;
    }
}
