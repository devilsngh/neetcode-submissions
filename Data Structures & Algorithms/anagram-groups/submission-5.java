class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] tempArr = str.toCharArray();
            Arrays.sort(tempArr);

            String temp = new String(tempArr);
            map.putIfAbsent(temp, new ArrayList<>());
            map.get(temp).add(str);
        }

        return new ArrayList<>(map.values());
    }
}
