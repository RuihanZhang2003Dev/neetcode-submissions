class Solution {
    public int numRescueBoats(int[] people, int limit) {
        /*
        idea: use counting sort to sort(here the counting sort is better since the input size is 
        small). then run 2 pointers to find the right amount of boat
        */
        int len = people.length;
        int max = 0;
        for (int w: people) max = Math.max(max, w);
        int[] freq= new int[max+1];
        for (int w: people) freq[w]++;
        
        int[] sorted = new int[len];
        int ind= 0;
        for (int i = 0; i< freq.length; i++) {
            int curFreq = freq[i];
            while (freq[i] > 0) {
                sorted[ind] = i;
                ind++;
                freq[i]--;
            }
        }

        // 2 pointers now
        int left = 0;
        int right = len -1;
        int count = 0;
        while (left <= right) {
            if (sorted[left] + sorted[right] > limit) {
                count++;
                right--;
            }
            else {
                count++;
                left++;
                right--;
            }
        }
        return count;
    }
}