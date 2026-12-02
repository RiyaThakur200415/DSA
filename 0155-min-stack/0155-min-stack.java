class MinStack 
{
    Stack<Integer> org_st;
    Stack<Integer> min_st;

    public MinStack() 
    {
        org_st = new Stack<>();
        min_st = new Stack<>();
    }
    
    public void push(int value) 
    {
        org_st.push(value);

        if(min_st.isEmpty() || value <= min_st.peek())
        {
            min_st.push(value);
        }
    }
    
    public void pop() 
    {
        if(org_st.peek().equals(min_st.peek()))
        {
            min_st.pop();
        }
        org_st.pop();
    }
    
    public int top() 
    {
        return org_st.peek(); 
    }
    
    public int getMin() 
    {
        return min_st.peek();
        
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */