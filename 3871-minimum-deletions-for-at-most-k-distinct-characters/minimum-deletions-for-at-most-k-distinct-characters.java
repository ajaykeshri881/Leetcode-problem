class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) freq[c - 'a']++;
        java.util.PriorityQueue<Integer> minHeap = new java.util.PriorityQueue<>();
        for (int f : freq) if (f > 0) minHeap.offer(f);
        int deletions = 0;
        while (minHeap.size() > k) deletions += minHeap.poll();
        return deletions;
    }
}