
class Solution 
{
    public int[] nextGreaterElement(int[] arr1, int[] arr2) 
    {
        HashMap<Integer, Integer> map = new HashMap<>();

        Stack<Integer> st = new Stack<>();

        // Process arr2 from right to left
        for(int i = arr2.length - 1; i >= 0; i--)
        {
            int curr = arr2[i];

            // Remove smaller and equal elements
            while(!st.isEmpty() && st.peek() <= curr)
            {
                st.pop();
            }

            // Store next greater element
            if(!st.isEmpty())
            {
                map.put(curr, st.peek());
            }
            else
            {
                map.put(curr, -1);
            }

            st.push(curr);
        }

        // Build result for arr1
        int res[] = new int[arr1.length];

        for(int i = 0; i < arr1.length; i++)
        {
            res[i] = map.get(arr1[i]);
        }

        return res;
    }
}
