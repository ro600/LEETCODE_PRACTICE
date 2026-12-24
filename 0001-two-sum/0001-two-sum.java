class Solution 
{
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> count = new HashMap<>();
        for(int i = 0;i<nums.length;i++)
        {
            count.put(nums[i],i);
        }
        for(int i=0;i<nums.length;i++)
        {
            if(count.containsKey(target-nums[i]) && count.get(target-nums[i])!=i)
            {
                return new int[]{i,count.get(target-nums[i])};
            }
        }
        
        return new int[]{};
    }
}