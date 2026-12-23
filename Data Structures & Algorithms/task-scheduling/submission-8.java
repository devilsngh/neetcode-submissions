class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] hash = new int[26];
        for (char task : tasks) {
            hash[task - 'A']++;
        }

        Queue<Integer> mh = new PriorityQueue<>(Collections.reverseOrder());
        for (int count : hash) {
            if (count > 0) mh.offer(count);
        }

        Queue<int[]> q = new LinkedList<>();
        int time = 0;
        while (!mh.isEmpty() || !q.isEmpty()) {
            time++;
            if (mh.isEmpty()) {
                time = q.peek()[1];
            } else {
                int count = mh.poll() - 1;
                if (count > 0) {
                    q.offer(new int[] {count, time + n});
                }
            }

            if (!q.isEmpty() && q.peek()[1] == time) {
                mh.add(q.poll()[0]);
            }
        }

        return time;
    }
}
