// Last updated: 02/12/2026, 21:42:35
1class Solution {
2    public int minMergedInteger(int[] nums) {
3        int min=Integer.MAX_VALUE;
4        for(int i=0;i<nums.length;i+=2){
5            min=Math.min(min,rev(nums[i],nums[i+1]));
6        }
7        return min;
8    }
9    public static int rev(int a,int b){
10        String ans=Integer.toString(a)+Integer.toString(b);
11        return Integer.parseInt(ans);
12    }
13}