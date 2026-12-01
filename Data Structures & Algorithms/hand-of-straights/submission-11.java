class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        /*
        idea: record the frequency of each hand, then build a minheap of hands base on its value, then
        build hand of straights in bulk
        */
        int len = hand.length;
        int[] freq = new int[1001];

        for (int value: hand) freq[value]++;

        PriorityQueue<Integer> queue = new PriorityQueue<>();
        for (int i = 0; i< freq.length; i++) {
            if (freq[i] > 0) queue.offer(i);
        }

        // then remove in bulk
        while (!queue.isEmpty()) {
            int cardVal = queue.poll();
            int cardFreq = freq[cardVal];
            if (cardFreq <= 0) continue;
            for (int i = cardVal; i< cardVal+ groupSize; i++) {
                if (freq[i] < cardFreq) return false;
                freq[i] -= cardFreq;
            }
        }

        return true;
    }
}
