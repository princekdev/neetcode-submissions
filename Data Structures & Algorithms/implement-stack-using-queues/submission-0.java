class MyStack {
    private java.util.Queue<Integer> q;

    public MyStack() {
        q = new java.util.LinkedList<>();
    }
    
    public void push(int x) {
        int size = q.size();
        q.offer(x);
        
        // Move all previous elements behind the newly pushed element
        for (int i = 0; i < size; i++) {
            q.offer(q.poll());
        }
    }
    
    public int pop() {
        return q.poll();
    }
    
    public int top() {
        return q.peek();
    }
    
    public boolean empty() {
        return q.isEmpty();
    }
}