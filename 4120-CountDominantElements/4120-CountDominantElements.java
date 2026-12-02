// Last updated: 02/12/2026, 21:19:44
1class Solution {
2    public int countDominantElements(int[] nums) {
3        if(nums.length==1) return 1;
4        int c=0;
5        if(nums[0]>=nums[1]) c++;
6        if(nums[nums.length-1]>=nums[nums.length-2])c++;
7        for(int i=1;i<nums.length-1;i++){
8         if (2.0 * nums[i] >= nums[i - 1] + nums[i + 1]) {
9    c++;
10} 
11        }
12        return c;
13    }
14    public static int avg(int a,int b){
15        return (a+b)/2;
16    }
17}