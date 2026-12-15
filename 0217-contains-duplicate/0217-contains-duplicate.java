class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet <Integer>  nums1 = new HashSet<>();
        for(int n : nums)
        {
            if(nums1.contains(n))
            {
                return true;
            }
            nums1.add(n);
        }
        return false;
    }

}