// Last updated: 13/12/2026, 14:00:54
1class Solution {
2    public int minimumIndex(int[] arr, int itemSize) {
3        int min=-1,ans=Integer.MAX_VALUE;
4        for(int i=0;i<arr.length;i++){
5            if(arr[i]-itemSize>=0){
6                if(arr[i]-itemSize<ans){
7                    ans=arr[i]-itemSize;
8                    min=i;
9                }
10            }
11        }
12        return min;
13    }
14}