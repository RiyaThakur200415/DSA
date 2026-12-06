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
            
            while(!st.isEmpty() && st.peek() > 0 && val < 0 && alive)
            {
                if(st.peek() < -val)
                {
                    st.pop();
                }
                else if(st.peek() == -val)
                {
                    st.pop();
                    alive = false;
                }
                else
                {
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
        for(int num : st)
        {
            res[i++] = num;
        }
        return res;
    }
}