class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> h1 = new HashMap<Integer,Integer>();
        for(int i=0;i<nums.length;i++) {
            int need = target-nums[i];
            if(h1.containsKey(need)) {
                int res[] = new int[2];
                res[0] = h1.get(need);
                res[1] = i;
                return res;
            }
            h1.put(nums[i],i);
        }
        return null;

    }
}