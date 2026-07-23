class Solution {
    public int lastStoneWeight(int[] stones) {
        Comparator<Integer> c = (a, b) -> b - a;
        PriorityQueue<Integer> maxQueue = new PriorityQueue<>(c);

        for (int i=0; i<stones.length; i++) {
            maxQueue.add(stones[i]);
        }

        while (maxQueue.size() > 1 ) {
            int stone1 = maxQueue.poll();
            int stone2 = maxQueue.poll();

            maxQueue.add(Math.abs(stone1 - stone2));
        }

        return maxQueue.peek();
    }
}
