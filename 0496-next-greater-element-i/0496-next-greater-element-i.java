class Solution 
{
    public int[] nextGreaterElement(int[] nums1, int[] nums2) 
    {
        Stack<Integer> st = new Stack<>();
        HashMap<Integer , Integer> hm = new HashMap<>();
        
        //Backwards iteration
        for(int i = nums2.length - 1 ; i >= 0 ; i--)
        {
            int val = nums2[i];
            while(!st.isEmpty() && val >= st.peek())
            {
                st.pop();
            }

            if(!st.isEmpty())
            {
                hm.put(val , st.peek());
            }
            else
            {
                hm.put(val , -1);
            }
            st.push(val);
        }

        int res[] = new int[nums1.length];
        for(int i = 0 ; i < res.length ; i++)
        {
            res[i] = hm.get(nums1[i]);
        }
        return res;
    }
}