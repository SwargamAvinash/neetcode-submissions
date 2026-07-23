class Solution {
    public int calPoints(String[] operations) {
        // Instead of using array list, Dequeue or Linked List is better.
        ArrayList<Integer> record = new ArrayList<Integer>();
        int ans = 0;

        for (int i=0; i<operations.length; i++) {
            String ops = operations[i];
            if (ops.equals("+")) {
                ans = ans + (record.getLast() + record.get(record.size() - 2));
                record.add((record.getLast() + record.get(record.size() - 2)));
            } else if (ops.equals("C")) {
                int remove = record.get(record.size() - 1);
                ans = ans - remove;
                record.remove(record.size() - 1); // Remove the last value in the record.
            } else if (ops.equals("D")) {
                ans = ans + (2 * record.getLast());
                record.add(2 * record.getLast());
            } else {
                record.add(Integer.valueOf(ops));
                ans = ans + Integer.valueOf(ops);
            }
            // System.out.println(ans);
        }

        return ans;
    }
}