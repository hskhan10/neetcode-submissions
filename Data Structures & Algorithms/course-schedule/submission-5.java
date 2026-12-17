class Solution {
    // Gemini assisted, DFS solution for reference.
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // Build the adjacency list: prereq -> list of dependent courses
        List<Integer>[] adj = new ArrayList[numCourses];
        for (int i = 0; i < numCourses; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int[] pair : prerequisites) {
            int course = pair[0];
            int prereq = pair[1];
            adj[prereq].add(course);
        }
        
        // State array to track traversal:
        // 0 = Unvisited (not touched yet)
        // 1 = Visiting (currently in the active recursion stack / path)
        // 2 = Visited (fully explored and confirmed safe)
        int[] state = new int[numCourses];
        
        // Run DFS from every node to handle disconnected graph components
        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0) {
                if (hasCycle(i, adj, state)) {
                    return false; // Cycle found, cannot complete all courses
                }
            }
        }
        
        return true; // No cycles detected across the entire graph
    }
    
    private boolean hasCycle(int course, List<Integer>[] adj, int[] state) {
        // If we encounter a node that is currently 'visiting', we've hit our own trail (cycle!)
        if (state[course] == 1) {
            return true;
        }
        
        // If the node has already been fully explored, it's safe
        if (state[course] == 2) {
            return false;
        }
        
        // Mark the current node as 'visiting' (entering the active path)
        state[course] = 1;
        
        // Recursively check all dependent neighbor courses
        for (int neighbor : adj[course]) {
            if (hasCycle(neighbor, adj, state)) {
                return true;
            }
        }
        
        // Backtracking complete: mark the node as fully 'visited' and safe
        state[course] = 2;
        return false;
    }
}
