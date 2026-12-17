class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        if (prerequisites.length == 0) {
            return true;
        }


        int[] indegree = new int[numCourses];

        // Calculate in-degree
        for (int[] pair : prerequisites) {
            indegree[pair[0]]++;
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
            for (int[] pair : prerequisites) {
                // If edge with outgoing neighbor identified
                if (pair[1] == course) {
                    // decrease indegree of neighbor
                    indegree[pair[0]]--;

                    // if new indegree is 0, add to queue
                    if (indegree[pair[0]] == 0) {
                        queue.add(pair[0]);
                    }
                } 
            }
        }

        if (numProcess == numCourses) {
            return true;
        }

        return false;
    }
}
