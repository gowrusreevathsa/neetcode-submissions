class MinStack {

    record Pair<K, V>(K first, V second){}
    Deque<Pair<Integer, Integer>> stack;
    private int min;

    public MinStack() {
        stack = new ArrayDeque<>();
        min = Integer.MAX_VALUE;
    }
    
    public void push(int val) {
        this.min = Math.min(min, val);
        this.stack.push(
            new Pair(val, this.min)
        );
    }
    
    public void pop() {
        stack.pop();
        if(stack.isEmpty()) {
            this.min = Integer.MAX_VALUE;
        }
        else {
            this.min = stack.peek().second();
        }
    }
    
    public int top() {
        return stack.peek().first();
    }
    
    public int getMin() {
        return stack.peek().second();
    }
}


/*
8(8)

8(8), 5(5)

8(8), 5(5), 6(5)


*/