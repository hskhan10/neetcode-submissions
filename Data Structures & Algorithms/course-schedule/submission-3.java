class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        if (prerequisites.length == 0) {
            return true;
        }

        int[] indegree = new int[numCourses];
        List<List<Integer>> adjList = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            adjList.add(new ArrayList<>());
        }

        // Calculate in-degree and build adj list
        for (int[] pair : prerequisites) {
            int src = pair[1];
            int dest = pair[0];
            indegree[dest]++;
            adjList.get(src).add(dest);
        }

        // First pass, add all courses with 0 in-degree
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        // Process queue
        int numProcess = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            numProcess++;
            // decrease all neighbors of course c - 1, 
            for (int neighbor : adjList.get(course)) {
                // decrease indegree of neighbor
                indegree[neighbor]--;

                // if new indegree is 0, add to queue
                if (indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            } 
        }

        if (numProcess == numCourses) {
            return true;
        }

        return false;
    }
}
