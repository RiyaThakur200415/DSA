class Solution 
{
    public int[] nextGreaterElement(int[] nums1, int[] nums2) 
    {
        int res[] = new int[nums1.length];

        for(int i = 0 ; i < nums1.length ; i++)
        {
            int val1 = nums1[i];
            int j = 0;
            while(nums2[j] != val1)
            {
                j++;
            }
            for(int k = j ; k < nums2.length ; k++)
            {
                if(nums2[k] > val1)
                {
                    res[i] = nums2[k];
                    break;
                }
            }
        }
        for(int i = 0 ; i < nums1.length ; i++)
        {
            if(res[i] == 0)
            {
                res[i] = -1;
            }
        }
        return res;
    }
}