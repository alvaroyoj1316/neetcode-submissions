class Solution {
    public boolean isValid(String s) {
        if (s.length() % 2 != 0) return false;
        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put(']', '[');
        map.put('}', '{');
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            Character c = s.charAt(i);
            
            if (!map.containsKey(c)) {
                stack.push(c);
                continue;
            }
            if (map.get(c) == stack.peek()) {
                stack.pop();
                continue;
            }
            else {
                return false;
            }
            
        } 
        if (stack.size() != 0 ) return false;
        return true;
        

    }
}
//(
//[
//{
