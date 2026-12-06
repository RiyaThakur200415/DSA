class Solution 
{
    public long subArrayRanges(int[] nums) 
    {
        int n = nums.length;
        long min = min_fn(nums);
        long max = max_fn(nums);
        return max - min;
    }

    static long min_fn(int arr[])
    {
        Stack<Integer> st = new Stack<>();
        int n = arr.length;

        int lse[] = new int[n];
        int rse[] = new int[n];

        //for left side
        for(int i = 0 ; i < n ; i++)
        {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i])
            {
                st.pop();
            }
            if(!st.isEmpty())
            {
                lse[i] = st.peek();
            }
            else{
                lse[i] = -1;
            }
            st.push(i);
        }

        st.clear();
        //for right side

        for(int i = n - 1 ; i >= 0 ; i--)
        {
            while(!st.isEmpty() && arr[st.peek()] > arr[i])
            {
                st.pop();
            }
            if(!st.isEmpty())
            {
                rse[i] = st.peek();
            }
            else{
                rse[i] = n;
            }
            st.push(i);
        }

        long sum = 0;
        for(int i = 0 ; i < n ; i++)
        {
            long left = i - lse[i];
            long right = rse[i] - i;

            long cont = (long)(arr[i] * left * right);
            sum += cont;
        }
        return sum;
    }

    static long max_fn(int arr[])
    {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();

        int lse[] = new int[n];
        int rse[] = new int[n];

        for(int i = 0 ; i < n ; i++)
        {
            while(!st.isEmpty() && arr[st.peek()] <= arr[i])
            {
                st.pop();
            }
            if(!st.isEmpty())
            {
                lse[i] = st.peek();
            }
            else{
                lse[i] = -1;
            }
            st.push(i);
        }

        st.clear();
        for(int i = n - 1 ; i >= 0 ; i--)
        {
            while(!st.isEmpty() && arr[st.peek()] < arr[i])
            {
                st.pop();
            }
            if(!st.isEmpty())
            {
                rse[i] = st.peek();
            }
            else{
                rse[i] = n;
            }
            st.push(i);
        }

        long sum = 0;
        for(int i = 0 ; i < n ; i++)
        {
            long left = i - lse[i];
            long right = rse[i] - i;

            long cont = (long)(arr[i] * left * right);
            sum += cont;
        }
        return sum;
    }
}