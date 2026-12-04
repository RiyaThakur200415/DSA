class Solution 
{
    public int[] nextGreaterElements(int[] nums) 
    {
        Stack<Integer> st = new Stack<>();
        int res[] = new int[nums.length];
        int n = nums.length;
        //Backward iteration
        for(int i = 2 * n - 1 ; i >= 0 ; i--)
        {
            int idx = i % nums.length;
            int val = nums[idx];

            while(!st.isEmpty() && val >= st.peek())
            {
                st.pop();
            }

            if(!st.isEmpty())
            {
                res[idx] = st.peek(); 
            }
            else
            {
                res[idx] = -1;
            }
            st.push(val);
        }
        return res;
    }
}