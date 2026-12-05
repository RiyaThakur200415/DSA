class Solution 
{
    public int sumSubarrayMins(int[] arr) 
    {
        int n = arr.length;

        int psl[] = new int[n];
        int nsl[] = new int[n];
        long mod = 1000000007;

        Stack<Integer> st = new Stack<>();

        //next smaller element for left side
        for(int i = 0 ; i < n ; i++)
        {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i])
            {
                st.pop();
            }
            if(!st.isEmpty())
            {
                psl[i] = st.peek();
            }
            else
            {
                psl[i] = -1;
            }
            st.push(i);
        }
        st.clear();

        //next smaller element for the right side
        for(int i = n - 1 ; i >= 0 ; i--)
        {
            while(!st.isEmpty() && arr[st.peek()] > arr[i])
            {
                st.pop();
            }
            if(!st.isEmpty())
            {
                nsl[i] = st.peek();
            }
            else
            {
                nsl[i] = n;
            }
            st.push(i);
        }


        //Contribution Logic part

        long sum = 0;

        for(int i = 0 ; i < n ; i++)
        {
            long left = i - psl[i];
            long right = nsl[i] - i;

            long con = (arr[i] * left % mod) * right % mod;

            sum = (sum + con) % mod;
        }
        return (int)sum;
    }
}