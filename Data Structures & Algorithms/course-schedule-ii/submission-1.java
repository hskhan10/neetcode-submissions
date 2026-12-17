class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer> result = new ArrayList<>();
        int[] indegree = new int[numCourses];
        List<List<Integer>> adjList = new ArrayList<>();

        //if (prerequisites.length == 0) { 
        //    return new int[]{};
        //}

        for (int i = 0; i < numCourses; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int[] pair : prerequisites) {
            int src = pair[1];
            int dest = pair[0];
            // src --> dest

            indegree[dest]++;
            adjList.get(src).add(dest);
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        while (!queue.isEmpty()) {
            int course = queue.poll();
            result.add(course);

            for (int neighbor : adjList.get(course)) {
                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        if (result.size() == numCourses) {
            return result.stream().mapToInt(i -> i).toArray();
        }

        return new int[]{};
    }
}
