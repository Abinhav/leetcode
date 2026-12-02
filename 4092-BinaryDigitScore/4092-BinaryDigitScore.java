// Last updated: 02/12/2026, 21:48:15
1class Solution {
2    public int calculateScore(int a, int b) {
3        int s1=count(Integer.toBinaryString(a));
4        int s2=count(Integer.toBinaryString(b));
5        if(s1>=s2) return s1*s2;
6        return s2/s1;
7    }
8    public static int count(String s){
9        int c=0;
10        for(char x:s.toCharArray()){
11            if(x=='1')c++;
12        }
13        return c;
14    }
15}