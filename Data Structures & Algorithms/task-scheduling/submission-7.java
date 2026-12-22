class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] hash = new int[26];
        for (char task : tasks) {
            hash[task - 'A']++;
        }

        Queue<Integer> mH = new PriorityQueue<>(Collections.reverseOrder());

        for (int count : hash) {
            if (count > 0) mH.add(count);
        }

        Queue<int[]> q = new LinkedList<>();
        int time = 0;

        while (!mH.isEmpty() || !q.isEmpty()) {
            time++;
            if (mH.isEmpty()) {
                time = q.peek()[1];
            } else {
                int count = mH.poll() - 1;
                if (count > 0) {
                    q.add(new int[] {count, time + n});
                }
            }

            if (!q.isEmpty() && q.peek()[1] == time) {
                mH.add(q.poll()[0]);
            }
        }

        return time;
    }
}
