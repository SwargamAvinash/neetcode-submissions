// Using 4. Quick Select Basically a step of Quick Sort 
// that would be a easy solution.. and the quickest. 
// Just need to find the partision.

class Solution {

    class NodeComparator implements Comparator<Node> {
        @Override
        public int compare(Node n1, Node n2) {
            // Compare by age property
            return Integer.compare(n1.distance, n2.distance);
        }
    }

    class Node {
        int distance;
        int index;
        
        Node(int distance, int index) {
            this.distance = distance;
            this.index = index;
        }
    }


    public int[][] kClosest(int[][] points, int k) {
        // Initialize the result array matching the return type
        int[][] ans = new int[k][2];
        PriorityQueue<Node> minPQ = new PriorityQueue<>(new NodeComparator());
        
        // Calculate distances and add nodes to the PriorityQueue
        for (int i = 0; i < points.length; i++) {
            int distance = (points[i][0] * points[i][0]) + (points[i][1] * points[i][1]);
            minPQ.add(new Node(distance, i));
        }
        
        // Extract the k closest points
        int count = 0;
        while (k > 0) {
            Node n = minPQ.poll(); // PriorityQueue uses poll(), not pop()
            ans[count] = points[n.index];
            count++;
            k--;
        }
        
        return ans;
    }

}
