class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<double[]> pq = new PriorityQueue<>(
                (a, b) -> Double.compare(b[0], a[0])
            );
        // For all points, calculate distance from origin (0, 0) and dump in a min heap
        Integer index = 0;
        for (int i = 0; i < points.length; i++) {
            double dist = Math.hypot(points[i][0], points[i][1]);

            pq.offer(new double[]{dist, index.doubleValue()});
            if (pq.size() > k) {
                pq.poll();
            }

            index++;
        }

        int[][] result = new int[k][];
        for (int i = 0; i < k; i++) {
            Double dIndex = Double.valueOf(pq.poll()[1]);
            int intIndex = dIndex.intValue();
            result[i] = points[intIndex];
        }

        return result;
    }
}
