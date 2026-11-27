boolean isValidBraces(String s) {
    if (s.length() % 2 != 0) return false;

    Deque<Character> stack = new ArrayDeque<>();

    for (var c : s.toCharArray()) {
        switch (c) {
            case '(' -> stack.push(')');
            case '[' -> stack.push(']');
            case '{' -> stack.push('}');
            default -> {
                if (stack.isEmpty() || stack.pop() != c) return false;
            }
        }
    }

    return stack.isEmpty();
}

void main() {
    var example = "()()()[{}]";

    IO.println(isValidBraces(example));
}