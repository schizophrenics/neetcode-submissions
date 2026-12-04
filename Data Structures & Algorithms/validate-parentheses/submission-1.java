class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        char[] charArray = s.toCharArray();

        HashMap<Character, Character> expected = new HashMap<>();

        expected.put('[', ']');
        expected.put('(', ')');
        expected.put('{', '}');

        HashSet<Character> openSet = new HashSet<>();

        openSet.add('{');
        openSet.add('(');
        openSet.add('[');

        for (int i = 0; i < s.length(); i++) {
            char current = charArray[i];
            if(stack.isEmpty()) {
                if (openSet.contains(current)) {
                    stack.push(current);
                } else {
                    return false;
                }
            }
            else if(openSet.contains(current)) {
                stack.push(current);
            } else {
                if (expected.get(stack.peek()) == current) {
                    stack.pop();
                } else {
                    return false;
                }
            }
        }
        if (stack.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }
}
