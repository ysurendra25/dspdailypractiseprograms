class Solution {
    public int[][] merge(int[][] intervals) {
        for(int i=0;i<intervals.length;i++) {
            for(int j=i+1;j<intervals.length;j++) {
                if(intervals[i][0]>intervals[j][0]) {
                    int[] temp = intervals[i];
                    intervals[i] = intervals[j];
                    intervals[j] = temp;
                }
            }
        }
        List<int[]> l1 = new ArrayList<>();
        int left = 0;
        int right = 0;
        while(left<intervals.length) {
            
            int start = intervals[left][0];
            int end = intervals[left][1];
            right = left+1;
            while(right<intervals.length && intervals[right][0]<=end) {
                end = Math.max(end,intervals[right][1]);
                right++;
            }
            left = right;
            l1.add(new int[]{start,end});
        }
        int arr[][] = new int[l1.size()][];
        for(int i=0;i<arr.length;i++) {
            arr[i] = l1.get(i);
        }
        return arr;
    }
}