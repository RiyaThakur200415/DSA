class Solution 
{
    public int[] asteroidCollision(int[] arr) 
    {
        Stack<Integer> st = new Stack<>();
        int n = arr.length;

        for(int i = 0 ; i < n ; i++)
        {
            int val = arr[i];
            boolean alive = true;

            if(!st.isEmpty() && st.peek() > 0 && val < 0)
            {
                while(!st.isEmpty() && st.peek() > 0 && Math.abs(st.peek()) < Math.abs(val))
                {
                    st.pop();
                }
                if(!st.isEmpty() && st.peek() > 0)
                {
                    if(Math.abs(st.peek()) == Math.abs(val))
                    {
                        st.pop();
                    }
                    alive = false;
                }
            }
            if(alive)
            {
                st.push(val);
            }
        }

        int res[] = new int[st.size()];
        int i = 0;
        for(int val : st)
        {
            res[i++] = val;
        }
        return res;
    }
}