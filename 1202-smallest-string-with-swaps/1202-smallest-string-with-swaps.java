import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);
        
        // 1. Group connected indices together
        for (List<Integer> pair : pairs) {
            dsu.union(pair.get(0), pair.get(1));
        }
        
        // 2. Map each root parent to a min-heap (PriorityQueue) of its component's characters
        Map<Integer, PriorityQueue<Character>> componentChars = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);
            componentChars.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }
        
        // 3. Reconstruct the string by pulling the smallest available char for each index's component
        StringBuilder result = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);
            result.append(componentChars.get(root).poll());
        }
        
        return result.toString();
    }
    
    // Standard Disjoint Set Union with Path Compression & Union by Rank
    private static class DSU {
        int[] parent;
        int[] rank;
        
        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }
        
        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
        
        void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX != rootY) {
                if (rank[rootX] < rank[rootY]) {
                    parent[rootX] = rootY;
                } else if (rank[rootX] > rank[rootY]) {
                    parent[rootY] = rootX;
                } else {
                    parent[rootY] = rootX;
                    rank[rootX]++;
                }
            }
        }
    }
}