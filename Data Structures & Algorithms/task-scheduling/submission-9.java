class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        for (int task : tasks) {
            count[task - 'A']++;
        }   

        int maxF = Arrays.stream(count).max().getAsInt();
        int maxCount = 0;
        for (int num : count) {
            if (num == maxF) maxCount++;
        }

        int time = (maxF - 1) * (n + 1) + maxCount;
        return Math.max(time, tasks.length);
    }
}
