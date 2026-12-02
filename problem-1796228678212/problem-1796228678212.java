// Last updated: 02/12/2026, 21:54:38
1class Solution {
2    public int peakValleyDifference(int[] nums) {
3        int p=0;
4        int v=0;
5        for(int i=1;i<nums.length-1;i++){
6            if(peak(nums[i-1],nums[i],nums[i+1])) p+=nums[i];
7            if(valley(nums[i-1],nums[i],nums[i+1])) v+=nums[i];
8        }
9        return p-v;
10    }
11    public static boolean peak(int a,int b,int c){
12        if(b>a && b>c) return true;
13        return false;
14    }
15    public static boolean valley(int a,int b,int c){
16        if(b<a && b<c) return true;
17        return false;
18    }
19}