class MyQueue 
{
    Stack<Integer> st;

    public MyQueue() 
    {
        st = new Stack<>();
    }
    
    public void push(int x) 
    {
        st.push(x);
    }
    
    public int pop() 
    {
        if(st.size() == 1)
        {
            return st.pop();
        }
        int val = st.pop();
        int ans = pop();
        st.push(val);
        return ans;
    }
    
    public int peek() 
    {
        if(st.size() == 1)
        {
            return st.peek();
        }
        int val = st.pop();
        int ans = peek();
        st.push(val);
        return ans;
    }
    
    public boolean empty() 
    {
        return st.isEmpty();   
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */