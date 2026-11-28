class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        
        for (String str: strs) {
            //iterate through and sort the string
            char[] strArr = str.toCharArray();
            Arrays.sort(strArr);
            String sortedStr = new String(strArr);
            map.putIfAbsent(sortedStr, new ArrayList<String>());
            map.get(sortedStr).add(str);
        }

        return new ArrayList<>(map.values());
    }
}
