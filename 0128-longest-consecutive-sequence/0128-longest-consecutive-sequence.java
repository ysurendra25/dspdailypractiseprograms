class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> h1 = new HashSet<>();
        for(int i=0;i<nums.length;i++) {
            h1.add(nums[i]);
        }
        int max = 0;
        for(int n:h1) {
            if(h1.contains(n+1)) {
                continue;
            }
                int count = 1;
                int val = n-1;
                boolean isTrue = true;
                
                    while(h1.contains(val)) {
                        count++;
                        val--;
                    } 
                
                max = Math.max(count,max);
        }
        return max;
    }
}