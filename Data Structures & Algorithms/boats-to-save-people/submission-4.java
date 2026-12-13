class Solution {
    public int numRescueBoats(int[] people, int limit) {
        /*
        idea: use counting sort to sort(here the counting sort is better since the input size is 
        small). then run 2 pointers to find the right amount of boat
        */
        int len = people.length;
        Map<Integer, Integer> fMap = new HashMap<>();
        int max = 0;
        for (int w: people) {
            fMap.put(w, fMap.getOrDefault(w, 0) +1);
            max = Math.max(max, w);
        }

        int[] sorted = new int[len];
        int ind= 0;
        for (int i = 0; i< max+1; i++) {
            int curFreq= fMap.getOrDefault(i, 0);
            while (curFreq > 0) {
                sorted[ind] = i;
                ind++;
                curFreq--;
            }
        }

        // 2 pointers now
        int right = len -1;
        int count = 0;
        while (right >= 0) {
            if (sorted[right] == 0) {
                right--;
                continue;
            }
            int left = right -1;
            boolean found = false;
            while (left >= 0) {
                if (sorted[left] == 0) {
                    left--;
                    continue;
                }
                int sum = sorted[left] + sorted[right];
                if (sum > limit) left--;
                else {
                    sorted[left] = 0;
                    sorted[right] = 0;
                    count++;
                    found = true;
                    break;
                }
            }
            if (!found) count++;
            right--;
            
        }
        return count;
    }
}