class MinStack {
    private Stack stack = new Stack<Integer>();
    private Stack minStack = new Stack<Integer>();
    public MinStack() {
        
    }
    
    public void push(int val) {
        stack.push(val);
        if(minStack.isEmpty()) {
            minStack.push(val);
        } else {
            minStack.push(Math.min(val,(int)minStack.peek()));
        }
    }
    
    public void pop() {
        stack.pop();
        minStack.pop();
    }
    
    public int top() {
        return (int)stack.peek();
    }
    
    public int getMin() {
        return (int)minStack.peek();
    }
}
